package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class mbe extends a2e {
    private static Map<Object, mbe> zzjr = new ConcurrentHashMap();
    protected tqe zzjp;
    private int zzjq;

    public mbe() {
        this.zzex = 0;
        this.zzjp = tqe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, mbe mbeVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(mbeVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            w5c.i(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    w5c.i(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, mbe mbeVar) {
        zzjr.put(cls, mbeVar);
    }

    public static mbe d(Class cls) {
        String str;
        mbe mbeVar = zzjr.get(cls);
        if (mbeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mbeVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                hv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (mbeVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return mbeVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((mbe) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        kme kmeVar = kme.c;
        kmeVar.getClass();
        return kmeVar.a(getClass()).f(this, (mbe) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        kme kmeVar = kme.c;
        kmeVar.getClass();
        int e = kmeVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        h7e.b(this, sb, 0);
        return sb.toString();
    }
}
