package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class bu4 {
    public static final lva b = new lva(0);
    public final hu4 a;

    public bu4(hu4 hu4Var) {
        this.a = hu4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        lva lvaVar = b;
        lva lvaVar2 = (lva) lvaVar.get(classLoader);
        if (lvaVar2 == null) {
            lvaVar2 = new lva(0);
            lvaVar.put(classLoader, lvaVar2);
        }
        Class cls = (Class) lvaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            lvaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(io4.x("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(io4.x("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final dt4 a(String str) {
        try {
            return (dt4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(io4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(io4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(io4.x("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(io4.x("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
