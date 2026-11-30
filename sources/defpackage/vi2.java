package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class vi2 {
    public static final vi2 c = new vi2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, ui2 ui2Var, a46 a46Var, Class cls) {
        a46 a46Var2 = (a46) hashMap.get(ui2Var);
        if (a46Var2 != null) {
            if (a46Var == a46Var2) {
                return;
            }
            String name = ui2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + a46Var2 + ", new value " + a46Var);
        }
        hashMap.put(ui2Var, a46Var);
    }

    public final ti2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            ti2 ti2Var = (ti2) hashMap2.get(superclass);
            if (ti2Var == null) {
                ti2Var = a(superclass, null);
            }
            hashMap.putAll(ti2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            ti2 ti2Var2 = (ti2) hashMap2.get(cls2);
            if (ti2Var2 == null) {
                ti2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : ti2Var2.b.entrySet()) {
                b(hashMap, (ui2) entry.getKey(), (a46) entry.getValue(), cls);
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
            zt7 zt7Var = (zt7) method.getAnnotation(zt7.class);
            if (zt7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (k46.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        kr5.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                a46 value = zt7Var.value();
                if (parameterTypes.length > 1) {
                    if (a46.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == a46.ON_ANY) {
                            i = 2;
                        } else {
                            kr5.i("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        kr5.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new ui2(i, method), value, cls);
                    z = true;
                } else {
                    kr5.i("cannot have more than 2 params");
                    return null;
                }
            }
        }
        ti2 ti2Var3 = new ti2(hashMap);
        hashMap2.put(cls, ti2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return ti2Var3;
    }
}
