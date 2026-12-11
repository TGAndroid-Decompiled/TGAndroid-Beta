package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class mt4 {
    public static final aua b = new aua(0);
    public final st4 a;

    public mt4(st4 st4Var) {
        this.a = st4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        aua auaVar = b;
        aua auaVar2 = (aua) auaVar.get(classLoader);
        if (auaVar2 == null) {
            auaVar2 = new aua(0);
            auaVar.put(classLoader, auaVar2);
        }
        Class cls = (Class) auaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            auaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(ah4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(ah4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final os4 a(String str) {
        try {
            return (os4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(ah4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(ah4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(ah4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(ah4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
