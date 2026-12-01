package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class ftd extends rjd {
    private static Map<Object, ftd> zzjr = new ConcurrentHashMap();
    protected m8e zzjp;
    private int zzjq;

    public ftd() {
        this.zzex = 0;
        this.zzjp = m8e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, ftd ftdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(ftdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            kic.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    kic.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, ftd ftdVar) {
        zzjr.put(cls, ftdVar);
    }

    public static ftd d(Class cls) {
        String str;
        ftd ftdVar = zzjr.get(cls);
        if (ftdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ftdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ftdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return ftdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((ftd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        c4e c4eVar = c4e.c;
        c4eVar.getClass();
        return c4eVar.a(getClass()).f(this, (ftd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        c4e c4eVar = c4e.c;
        c4eVar.getClass();
        int e = c4eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        zod.b(this, sb, 0);
        return sb.toString();
    }
}
