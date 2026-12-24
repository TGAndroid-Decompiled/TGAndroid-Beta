package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class bz4 {
    public static final f5b b = new f5b(0);
    public final hz4 a;

    public bz4(hz4 hz4Var) {
        this.a = hz4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        f5b f5bVar = b;
        f5b f5bVar2 = (f5b) f5bVar.get(classLoader);
        if (f5bVar2 == null) {
            f5bVar2 = new f5b(0);
            f5bVar.put(classLoader, f5bVar2);
        }
        Class cls = (Class) f5bVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            f5bVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(yz6.m("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(yz6.m("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final ey4 a(String str) {
        try {
            return (ey4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(yz6.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(yz6.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(yz6.m("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(yz6.m("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
