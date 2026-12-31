package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class is4 {
    public static final zoa b = new zoa(0);
    public final os4 a;

    public is4(os4 os4Var) {
        this.a = os4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        zoa zoaVar = b;
        zoa zoaVar2 = (zoa) zoaVar.get(classLoader);
        if (zoaVar2 == null) {
            zoaVar2 = new zoa(0);
            zoaVar.put(classLoader, zoaVar2);
        }
        Class cls = (Class) zoaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            zoaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(zo6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(zo6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final mr4 a(String str) {
        try {
            return (mr4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(zo6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(zo6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(zo6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(zo6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
