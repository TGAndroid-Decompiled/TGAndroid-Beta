package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class fud extends skd {
    private static Map<Object, fud> zzjr = new ConcurrentHashMap();
    protected m9e zzjp;
    private int zzjq;

    public fud() {
        this.zzex = 0;
        this.zzjp = m9e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, fud fudVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(fudVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            rkc.f(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    rkc.f(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, fud fudVar) {
        zzjr.put(cls, fudVar);
    }

    public static fud d(Class cls) {
        String str;
        fud fudVar = zzjr.get(cls);
        if (fudVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                fudVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (fudVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return fudVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((fud) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        c5e c5eVar = c5e.c;
        c5eVar.getClass();
        return c5eVar.a(getClass()).f(this, (fud) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        c5e c5eVar = c5e.c;
        c5eVar.getClass();
        int e = c5eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        aqd.b(this, sb, 0);
        return sb.toString();
    }
}
