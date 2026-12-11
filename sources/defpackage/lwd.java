package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class lwd extends ymd {
    private static Map<Object, lwd> zzjr = new ConcurrentHashMap();
    protected sbe zzjp;
    private int zzjq;

    public lwd() {
        this.zzex = 0;
        this.zzjp = sbe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, lwd lwdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(lwdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            odc.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    odc.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, lwd lwdVar) {
        zzjr.put(cls, lwdVar);
    }

    public static lwd d(Class cls) {
        String str;
        lwd lwdVar = zzjr.get(cls);
        if (lwdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lwdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                fu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (lwdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return lwdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((lwd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        i7e i7eVar = i7e.c;
        i7eVar.getClass();
        return i7eVar.a(getClass()).f(this, (lwd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        i7e i7eVar = i7e.c;
        i7eVar.getClass();
        int e = i7eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gsd.b(this, sb, 0);
        return sb.toString();
    }
}
