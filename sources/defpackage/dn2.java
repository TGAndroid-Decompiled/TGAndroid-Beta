package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class dn2 {
    public static final dn2 c = new dn2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, cn2 cn2Var, dg6 dg6Var, Class cls) {
        dg6 dg6Var2 = (dg6) hashMap.get(cn2Var);
        if (dg6Var2 != null) {
            if (dg6Var == dg6Var2) {
                return;
            }
            String name = cn2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + dg6Var2 + ", new value " + dg6Var);
        }
        hashMap.put(cn2Var, dg6Var);
    }

    public final bn2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            bn2 bn2Var = (bn2) hashMap2.get(superclass);
            if (bn2Var == null) {
                bn2Var = a(superclass, null);
            }
            hashMap.putAll(bn2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            bn2 bn2Var2 = (bn2) hashMap2.get(cls2);
            if (bn2Var2 == null) {
                bn2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : bn2Var2.b.entrySet()) {
                b(hashMap, (cn2) entry.getKey(), (dg6) entry.getValue(), cls);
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
            o88 o88Var = (o88) method.getAnnotation(o88.class);
            if (o88Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (ng6.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        wo6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                dg6 value = o88Var.value();
                if (parameterTypes.length > 1) {
                    if (dg6.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == dg6.ON_ANY) {
                            i = 2;
                        } else {
                            wo6.j("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        wo6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new cn2(i, method), value, cls);
                    z = true;
                } else {
                    wo6.j("cannot have more than 2 params");
                    return null;
                }
            }
        }
        bn2 bn2Var3 = new bn2(hashMap);
        hashMap2.put(cls, bn2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return bn2Var3;
    }
}
