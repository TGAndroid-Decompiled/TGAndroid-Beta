package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class swd extends fnd {
    private static Map<Object, swd> zzjr = new ConcurrentHashMap();
    protected zbe zzjp;
    private int zzjq;

    public swd() {
        this.zzex = 0;
        this.zzjp = zbe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, swd swdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(swdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            ffc.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    ffc.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, swd swdVar) {
        zzjr.put(cls, swdVar);
    }

    public static swd d(Class cls) {
        String str;
        swd swdVar = zzjr.get(cls);
        if (swdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                swdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                hu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (swdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return swdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((swd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        p7e p7eVar = p7e.c;
        p7eVar.getClass();
        return p7eVar.a(getClass()).f(this, (swd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        p7e p7eVar = p7e.c;
        p7eVar.getClass();
        int e = p7eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        msd.b(this, sb, 0);
        return sb.toString();
    }
}
