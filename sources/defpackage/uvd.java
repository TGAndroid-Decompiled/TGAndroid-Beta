package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class uvd extends hmd {
    private static Map<Object, uvd> zzjr = new ConcurrentHashMap();
    protected bbe zzjp;
    private int zzjq;

    public uvd() {
        this.zzex = 0;
        this.zzjp = bbe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, uvd uvdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(uvdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            ucc.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    ucc.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, uvd uvdVar) {
        zzjr.put(cls, uvdVar);
    }

    public static uvd d(Class cls) {
        String str;
        uvd uvdVar = zzjr.get(cls);
        if (uvdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uvdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                zt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (uvdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return uvdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((uvd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        r6e r6eVar = r6e.c;
        r6eVar.getClass();
        return r6eVar.a(getClass()).f(this, (uvd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        r6e r6eVar = r6e.c;
        r6eVar.getClass();
        int e = r6eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        prd.b(this, sb, 0);
        return sb.toString();
    }
}
