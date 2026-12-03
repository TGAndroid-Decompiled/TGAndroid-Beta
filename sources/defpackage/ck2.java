package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class ck2 {
    public static final ck2 c = new ck2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, bk2 bk2Var, u66 u66Var, Class cls) {
        u66 u66Var2 = (u66) hashMap.get(bk2Var);
        if (u66Var2 != null) {
            if (u66Var == u66Var2) {
                return;
            }
            String name = bk2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + u66Var2 + ", new value " + u66Var);
        }
        hashMap.put(bk2Var, u66Var);
    }

    public final ak2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            ak2 ak2Var = (ak2) hashMap2.get(superclass);
            if (ak2Var == null) {
                ak2Var = a(superclass, null);
            }
            hashMap.putAll(ak2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            ak2 ak2Var2 = (ak2) hashMap2.get(cls2);
            if (ak2Var2 == null) {
                ak2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : ak2Var2.b.entrySet()) {
                b(hashMap, (bk2) entry.getKey(), (u66) entry.getValue(), cls);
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
            bx7 bx7Var = (bx7) method.getAnnotation(bx7.class);
            if (bx7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (e76.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        nf6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                u66 value = bx7Var.value();
                if (parameterTypes.length > 1) {
                    if (u66.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == u66.ON_ANY) {
                            i = 2;
                        } else {
                            nf6.i("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        nf6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new bk2(i, method), value, cls);
                    z = true;
                } else {
                    nf6.i("cannot have more than 2 params");
                    return null;
                }
            }
        }
        ak2 ak2Var3 = new ak2(hashMap);
        hashMap2.put(cls, ak2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return ak2Var3;
    }
}
