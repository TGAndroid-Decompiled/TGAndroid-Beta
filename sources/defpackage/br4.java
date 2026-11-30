package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class br4 {
    public static final goa b = new goa(0);
    public final hr4 a;

    public br4(hr4 hr4Var) {
        this.a = hr4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        goa goaVar = b;
        goa goaVar2 = (goa) goaVar.get(classLoader);
        if (goaVar2 == null) {
            goaVar2 = new goa(0);
            goaVar.put(classLoader, goaVar2);
        }
        Class cls = (Class) goaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            goaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(me4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(me4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final eq4 a(String str) {
        try {
            return (eq4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(me4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(me4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(me4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(me4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
