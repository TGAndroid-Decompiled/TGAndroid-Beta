package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class ik2 {
    public static final ik2 c = new ik2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, hk2 hk2Var, x96 x96Var, Class cls) {
        x96 x96Var2 = (x96) hashMap.get(hk2Var);
        if (x96Var2 != null) {
            if (x96Var == x96Var2) {
                return;
            }
            String name = hk2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + x96Var2 + ", new value " + x96Var);
        }
        hashMap.put(hk2Var, x96Var);
    }

    public final gk2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            gk2 gk2Var = (gk2) hashMap2.get(superclass);
            if (gk2Var == null) {
                gk2Var = a(superclass, null);
            }
            hashMap.putAll(gk2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            gk2 gk2Var2 = (gk2) hashMap2.get(cls2);
            if (gk2Var2 == null) {
                gk2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : gk2Var2.b.entrySet()) {
                b(hashMap, (hk2) entry.getKey(), (x96) entry.getValue(), cls);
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
            k28 k28Var = (k28) method.getAnnotation(k28.class);
            if (k28Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (ha6.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        ej6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                x96 value = k28Var.value();
                if (parameterTypes.length > 1) {
                    if (x96.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == x96.ON_ANY) {
                            i = 2;
                        } else {
                            ej6.j("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        ej6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new hk2(i, method), value, cls);
                    z = true;
                } else {
                    ej6.j("cannot have more than 2 params");
                    return null;
                }
            }
        }
        gk2 gk2Var3 = new gk2(hashMap);
        hashMap2.put(cls, gk2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return gk2Var3;
    }
}
