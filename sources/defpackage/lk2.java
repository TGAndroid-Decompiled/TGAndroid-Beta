package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class lk2 {
    public static final lk2 c = new lk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, kk2 kk2Var, p86 p86Var, Class cls) {
        p86 p86Var2 = (p86) hashMap.get(kk2Var);
        if (p86Var2 != null) {
            if (p86Var == p86Var2) {
                return;
            }
            String name = kk2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + p86Var2 + ", new value " + p86Var);
        }
        hashMap.put(kk2Var, p86Var);
    }

    public final jk2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            jk2 jk2Var = (jk2) hashMap2.get(superclass);
            if (jk2Var == null) {
                jk2Var = a(superclass, null);
            }
            hashMap.putAll(jk2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            jk2 jk2Var2 = (jk2) hashMap2.get(cls2);
            if (jk2Var2 == null) {
                jk2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : jk2Var2.b.entrySet()) {
                b(hashMap, (kk2) entry.getKey(), (p86) entry.getValue(), cls);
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
            kz7 kz7Var = (kz7) method.getAnnotation(kz7.class);
            if (kz7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (z86.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        ih6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                p86 value = kz7Var.value();
                if (parameterTypes.length > 1) {
                    if (p86.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == p86.ON_ANY) {
                            i = 2;
                        } else {
                            ih6.i("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        ih6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new kk2(i, method), value, cls);
                    z = true;
                } else {
                    ih6.i("cannot have more than 2 params");
                    return null;
                }
            }
        }
        jk2 jk2Var3 = new jk2(hashMap);
        hashMap2.put(cls, jk2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return jk2Var3;
    }
}
