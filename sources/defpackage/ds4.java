package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class ds4 {
    public static final uqa b = new uqa(0);
    public final js4 a;

    public ds4(js4 js4Var) {
        this.a = js4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        uqa uqaVar = b;
        uqa uqaVar2 = (uqa) uqaVar.get(classLoader);
        if (uqaVar2 == null) {
            uqaVar2 = new uqa(0);
            uqaVar.put(classLoader, uqaVar2);
        }
        Class cls = (Class) uqaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            uqaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(sw6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(sw6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final gr4 a(String str) {
        try {
            return (gr4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(sw6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(sw6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(sw6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(sw6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
