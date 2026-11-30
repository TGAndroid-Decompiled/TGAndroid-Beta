package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class bsd extends oid {
    private static Map<Object, bsd> zzjr = new ConcurrentHashMap();
    protected j7e zzjp;
    private int zzjq;

    public bsd() {
        this.zzex = 0;
        this.zzjp = j7e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, bsd bsdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(bsdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            fhc.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    fhc.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, bsd bsdVar) {
        zzjr.put(cls, bsdVar);
    }

    public static bsd d(Class cls) {
        String str;
        bsd bsdVar = zzjr.get(cls);
        if (bsdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bsdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                js3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bsdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return bsdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((bsd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        z2e z2eVar = z2e.c;
        z2eVar.getClass();
        return z2eVar.a(getClass()).f(this, (bsd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        z2e z2eVar = z2e.c;
        z2eVar.getClass();
        int e = z2eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        vnd.b(this, sb, 0);
        return sb.toString();
    }
}
