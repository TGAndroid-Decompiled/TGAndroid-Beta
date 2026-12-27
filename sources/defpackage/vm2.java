package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class vm2 {
    public static final vm2 c = new vm2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, um2 um2Var, vf6 vf6Var, Class cls) {
        vf6 vf6Var2 = (vf6) hashMap.get(um2Var);
        if (vf6Var2 != null) {
            if (vf6Var == vf6Var2) {
                return;
            }
            String name = um2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + vf6Var2 + ", new value " + vf6Var);
        }
        hashMap.put(um2Var, vf6Var);
    }

    public final tm2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            tm2 tm2Var = (tm2) hashMap2.get(superclass);
            if (tm2Var == null) {
                tm2Var = a(superclass, null);
            }
            hashMap.putAll(tm2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            tm2 tm2Var2 = (tm2) hashMap2.get(cls2);
            if (tm2Var2 == null) {
                tm2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : tm2Var2.b.entrySet()) {
                b(hashMap, (um2) entry.getKey(), (vf6) entry.getValue(), cls);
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
            j88 j88Var = (j88) method.getAnnotation(j88.class);
            if (j88Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (fg6.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        po6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                vf6 value = j88Var.value();
                if (parameterTypes.length > 1) {
                    if (vf6.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == vf6.ON_ANY) {
                            i = 2;
                        } else {
                            po6.j("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        po6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new um2(i, method), value, cls);
                    z = true;
                } else {
                    po6.j("cannot have more than 2 params");
                    return null;
                }
            }
        }
        tm2 tm2Var3 = new tm2(hashMap);
        hashMap2.put(cls, tm2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return tm2Var3;
    }
}
