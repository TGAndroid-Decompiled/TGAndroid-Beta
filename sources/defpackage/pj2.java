package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class pj2 {
    public static final pj2 c = new pj2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, oj2 oj2Var, b66 b66Var, Class cls) {
        b66 b66Var2 = (b66) hashMap.get(oj2Var);
        if (b66Var2 != null) {
            if (b66Var == b66Var2) {
                return;
            }
            String name = oj2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + b66Var2 + ", new value " + b66Var);
        }
        hashMap.put(oj2Var, b66Var);
    }

    public final nj2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            nj2 nj2Var = (nj2) hashMap2.get(superclass);
            if (nj2Var == null) {
                nj2Var = a(superclass, null);
            }
            hashMap.putAll(nj2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            nj2 nj2Var2 = (nj2) hashMap2.get(cls2);
            if (nj2Var2 == null) {
                nj2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : nj2Var2.b.entrySet()) {
                b(hashMap, (oj2) entry.getKey(), (b66) entry.getValue(), cls);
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
            lw7 lw7Var = (lw7) method.getAnnotation(lw7.class);
            if (lw7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (l66.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        ue6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                b66 value = lw7Var.value();
                if (parameterTypes.length > 1) {
                    if (b66.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == b66.ON_ANY) {
                            i = 2;
                        } else {
                            ue6.j("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        ue6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new oj2(i, method), value, cls);
                    z = true;
                } else {
                    ue6.j("cannot have more than 2 params");
                    return null;
                }
            }
        }
        nj2 nj2Var3 = new nj2(hashMap);
        hashMap2.put(cls, nj2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return nj2Var3;
    }
}
