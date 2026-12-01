package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class ctd extends ojd {
    private static Map<Object, ctd> zzjr = new ConcurrentHashMap();
    protected j8e zzjp;
    private int zzjq;

    public ctd() {
        this.zzex = 0;
        this.zzjp = j8e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, ctd ctdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(ctdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            hic.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    hic.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, ctd ctdVar) {
        zzjr.put(cls, ctdVar);
    }

    public static ctd d(Class cls) {
        String str;
        ctd ctdVar = zzjr.get(cls);
        if (ctdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ctdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ctdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return ctdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((ctd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        z3e z3eVar = z3e.c;
        z3eVar.getClass();
        return z3eVar.a(getClass()).f(this, (ctd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        z3e z3eVar = z3e.c;
        z3eVar.getClass();
        int e = z3eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        wod.b(this, sb, 0);
        return sb.toString();
    }
}
