package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class vu4 {
    public static final wta b = new wta(0);
    public final bv4 a;

    public vu4(bv4 bv4Var) {
        this.a = bv4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        wta wtaVar = b;
        wta wtaVar2 = (wta) wtaVar.get(classLoader);
        if (wtaVar2 == null) {
            wtaVar2 = new wta(0);
            wtaVar.put(classLoader, wtaVar2);
        }
        Class cls = (Class) wtaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            wtaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(ss6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(ss6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final zt4 a(String str) {
        try {
            return (zt4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(ss6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(ss6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(ss6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(ss6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
