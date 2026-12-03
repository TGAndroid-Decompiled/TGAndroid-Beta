package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class dk2 {
    public static final dk2 c = new dk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, ck2 ck2Var, w66 w66Var, Class cls) {
        w66 w66Var2 = (w66) hashMap.get(ck2Var);
        if (w66Var2 != null) {
            if (w66Var == w66Var2) {
                return;
            }
            String name = ck2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + w66Var2 + ", new value " + w66Var);
        }
        hashMap.put(ck2Var, w66Var);
    }

    public final bk2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            bk2 bk2Var = (bk2) hashMap2.get(superclass);
            if (bk2Var == null) {
                bk2Var = a(superclass, null);
            }
            hashMap.putAll(bk2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            bk2 bk2Var2 = (bk2) hashMap2.get(cls2);
            if (bk2Var2 == null) {
                bk2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : bk2Var2.b.entrySet()) {
                b(hashMap, (ck2) entry.getKey(), (w66) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            cx7 cx7Var = (cx7) method.getAnnotation(cx7.class);
            if (cx7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (g76.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        pf6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                w66 value = cx7Var.value();
                if (parameterTypes.length > 1) {
                    if (w66.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == w66.ON_ANY) {
                            i = 2;
                        } else {
                            pf6.i("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        pf6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new ck2(i, method), value, cls);
                    z = true;
                } else {
                    pf6.i("cannot have more than 2 params");
                    return null;
                }
            }
        }
        bk2 bk2Var3 = new bk2(hashMap);
        hashMap2.put(cls, bk2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return bk2Var3;
    }
}
