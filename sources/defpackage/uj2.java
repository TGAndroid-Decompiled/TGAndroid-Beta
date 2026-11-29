package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class uj2 {
    public static final uj2 c = new uj2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, tj2 tj2Var, v46 v46Var, Class cls) {
        v46 v46Var2 = (v46) hashMap.get(tj2Var);
        if (v46Var2 != null) {
            if (v46Var == v46Var2) {
                return;
            }
            String name = tj2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + v46Var2 + ", new value " + v46Var);
        }
        hashMap.put(tj2Var, v46Var);
    }

    public final sj2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            sj2 sj2Var = (sj2) hashMap2.get(superclass);
            if (sj2Var == null) {
                sj2Var = a(superclass, null);
            }
            hashMap.putAll(sj2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            sj2 sj2Var2 = (sj2) hashMap2.get(cls2);
            if (sj2Var2 == null) {
                sj2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : sj2Var2.b.entrySet()) {
                b(hashMap, (tj2) entry.getKey(), (v46) entry.getValue(), cls);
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
            ju7 ju7Var = (ju7) method.getAnnotation(ju7.class);
            if (ju7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (f56.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        no5.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                v46 value = ju7Var.value();
                if (parameterTypes.length > 1) {
                    if (v46.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == v46.ON_ANY) {
                            i = 2;
                        } else {
                            no5.i("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        no5.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new tj2(i, method), value, cls);
                    z = true;
                } else {
                    no5.i("cannot have more than 2 params");
                    return null;
                }
            }
        }
        sj2 sj2Var3 = new sj2(hashMap);
        hashMap2.put(cls, sj2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return sj2Var3;
    }
}
