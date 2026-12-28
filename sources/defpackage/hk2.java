package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class hk2 {
    public static final hk2 c = new hk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, gk2 gk2Var, t96 t96Var, Class cls) {
        t96 t96Var2 = (t96) hashMap.get(gk2Var);
        if (t96Var2 != null) {
            if (t96Var == t96Var2) {
                return;
            }
            String name = gk2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + t96Var2 + ", new value " + t96Var);
        }
        hashMap.put(gk2Var, t96Var);
    }

    public final fk2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            fk2 fk2Var = (fk2) hashMap2.get(superclass);
            if (fk2Var == null) {
                fk2Var = a(superclass, null);
            }
            hashMap.putAll(fk2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            fk2 fk2Var2 = (fk2) hashMap2.get(cls2);
            if (fk2Var2 == null) {
                fk2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : fk2Var2.b.entrySet()) {
                b(hashMap, (gk2) entry.getKey(), (t96) entry.getValue(), cls);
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
            t08 t08Var = (t08) method.getAnnotation(t08.class);
            if (t08Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (da6.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        ji6.l("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                t96 value = t08Var.value();
                if (parameterTypes.length > 1) {
                    if (t96.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == t96.ON_ANY) {
                            i = 2;
                        } else {
                            ji6.l("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        ji6.l("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new gk2(i, method), value, cls);
                    z = true;
                } else {
                    ji6.l("cannot have more than 2 params");
                    return null;
                }
            }
        }
        fk2 fk2Var3 = new fk2(hashMap);
        hashMap2.put(cls, fk2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return fk2Var3;
    }
}
