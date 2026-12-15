package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class pyd extends cpd {
    private static Map<Object, pyd> zzjr = new ConcurrentHashMap();
    protected wde zzjp;
    private int zzjq;

    public pyd() {
        this.zzex = 0;
        this.zzjp = wde.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, pyd pydVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(pydVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            pfc.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    pfc.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, pyd pydVar) {
        zzjr.put(cls, pydVar);
    }

    public static pyd d(Class cls) {
        String str;
        pyd pydVar = zzjr.get(cls);
        if (pydVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pydVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (pydVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return pydVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((pyd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        m9e m9eVar = m9e.c;
        m9eVar.getClass();
        return m9eVar.a(getClass()).f(this, (pyd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        m9e m9eVar = m9e.c;
        m9eVar.getClass();
        int e = m9eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        jud.b(this, sb, 0);
        return sb.toString();
    }
}
