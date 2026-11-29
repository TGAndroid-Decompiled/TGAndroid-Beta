package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class gr4 {
    public static final poa b = new poa(0);
    public final mr4 a;

    public gr4(mr4 mr4Var) {
        this.a = mr4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        poa poaVar = b;
        poa poaVar2 = (poa) poaVar.get(classLoader);
        if (poaVar2 == null) {
            poaVar2 = new poa(0);
            poaVar.put(classLoader, poaVar2);
        }
        Class cls = (Class) poaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            poaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(te4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(te4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final jq4 a(String str) {
        try {
            return (jq4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(te4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(te4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(te4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(te4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
