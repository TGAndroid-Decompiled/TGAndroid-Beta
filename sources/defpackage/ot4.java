package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class ot4 {
    public static final hua b = new hua(0);
    public final ut4 a;

    public ot4(ut4 ut4Var) {
        this.a = ut4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        hua huaVar = b;
        hua huaVar2 = (hua) huaVar.get(classLoader);
        if (huaVar2 == null) {
            huaVar2 = new hua(0);
            huaVar.put(classLoader, huaVar2);
        }
        Class cls = (Class) huaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            huaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(bh4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(bh4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final qs4 a(String str) {
        try {
            return (qs4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(bh4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(bh4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(bh4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(bh4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
