package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class hk2 {
    public static final hk2 c = new hk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, gk2 gk2Var, k76 k76Var, Class cls) {
        k76 k76Var2 = (k76) hashMap.get(gk2Var);
        if (k76Var2 != null) {
            if (k76Var == k76Var2) {
                return;
            }
            String name = gk2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + k76Var2 + ", new value " + k76Var);
        }
        hashMap.put(gk2Var, k76Var);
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
                b(hashMap, (gk2) entry.getKey(), (k76) entry.getValue(), cls);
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
            sy7 sy7Var = (sy7) method.getAnnotation(sy7.class);
            if (sy7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (u76.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        eg6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                k76 value = sy7Var.value();
                if (parameterTypes.length > 1) {
                    if (k76.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == k76.ON_ANY) {
                            i = 2;
                        } else {
                            eg6.i("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        eg6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new gk2(i, method), value, cls);
                    z = true;
                } else {
                    eg6.i("cannot have more than 2 params");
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
