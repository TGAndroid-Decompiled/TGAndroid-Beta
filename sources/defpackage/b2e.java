package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class b2e extends msd {
    private static Map<Object, b2e> zzjr = new ConcurrentHashMap();
    protected hhe zzjp;
    private int zzjq;

    public b2e() {
        this.zzex = 0;
        this.zzjp = hhe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, b2e b2eVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(b2eVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            xhc.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    xhc.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, b2e b2eVar) {
        zzjr.put(cls, b2eVar);
    }

    public static b2e d(Class cls) {
        String str;
        b2e b2eVar = zzjr.get(cls);
        if (b2eVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                b2eVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (b2eVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return b2eVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((b2e) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        wce wceVar = wce.c;
        wceVar.getClass();
        return wceVar.a(getClass()).f(this, (b2e) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        wce wceVar = wce.c;
        wceVar.getClass();
        int e = wceVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        qxd.b(this, sb, 0);
        return sb.toString();
    }
}
