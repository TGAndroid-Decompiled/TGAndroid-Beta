package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class vs4 {
    public static final kra b = new kra(0);
    public final bt4 a;

    public vs4(bt4 bt4Var) {
        this.a = bt4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        kra kraVar = b;
        kra kraVar2 = (kra) kraVar.get(classLoader);
        if (kraVar2 == null) {
            kraVar2 = new kra(0);
            kraVar.put(classLoader, kraVar2);
        }
        Class cls = (Class) kraVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            kraVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(ig4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(ig4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final yr4 a(String str) {
        try {
            return (yr4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(ig4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(ig4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(ig4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(ig4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
