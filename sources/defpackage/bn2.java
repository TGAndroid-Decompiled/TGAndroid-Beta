package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class bn2 {
    public static final bn2 c = new bn2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, an2 an2Var, ag6 ag6Var, Class cls) {
        ag6 ag6Var2 = (ag6) hashMap.get(an2Var);
        if (ag6Var2 != null) {
            if (ag6Var == ag6Var2) {
                return;
            }
            String name = an2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + ag6Var2 + ", new value " + ag6Var);
        }
        hashMap.put(an2Var, ag6Var);
    }

    public final zm2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            zm2 zm2Var = (zm2) hashMap2.get(superclass);
            if (zm2Var == null) {
                zm2Var = a(superclass, null);
            }
            hashMap.putAll(zm2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            zm2 zm2Var2 = (zm2) hashMap2.get(cls2);
            if (zm2Var2 == null) {
                zm2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : zm2Var2.b.entrySet()) {
                b(hashMap, (an2) entry.getKey(), (ag6) entry.getValue(), cls);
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
            r78 r78Var = (r78) method.getAnnotation(r78.class);
            if (r78Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (kg6.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        to6.k("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                ag6 value = r78Var.value();
                if (parameterTypes.length > 1) {
                    if (ag6.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == ag6.ON_ANY) {
                            i = 2;
                        } else {
                            to6.k("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        to6.k("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new an2(i, method), value, cls);
                    z = true;
                } else {
                    to6.k("cannot have more than 2 params");
                    return null;
                }
            }
        }
        zm2 zm2Var3 = new zm2(hashMap);
        hashMap2.put(cls, zm2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return zm2Var3;
    }
}
