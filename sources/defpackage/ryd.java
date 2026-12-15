package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class ryd extends epd {
    private static Map<Object, ryd> zzjr = new ConcurrentHashMap();
    protected yde zzjp;
    private int zzjq;

    public ryd() {
        this.zzex = 0;
        this.zzjp = yde.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, ryd rydVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(rydVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            rfc.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    rfc.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, ryd rydVar) {
        zzjr.put(cls, rydVar);
    }

    public static ryd d(Class cls) {
        String str;
        ryd rydVar = zzjr.get(cls);
        if (rydVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rydVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (rydVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return rydVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((ryd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        o9e o9eVar = o9e.c;
        o9eVar.getClass();
        return o9eVar.a(getClass()).f(this, (ryd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        o9e o9eVar = o9e.c;
        o9eVar.getClass();
        int e = o9eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lud.b(this, sb, 0);
        return sb.toString();
    }
}
