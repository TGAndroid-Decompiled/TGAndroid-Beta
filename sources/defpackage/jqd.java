package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class jqd extends wgd {
    private static Map<Object, jqd> zzjr = new ConcurrentHashMap();
    protected q5e zzjp;
    private int zzjq;

    public jqd() {
        this.zzex = 0;
        this.zzjp = q5e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, jqd jqdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(jqdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            wtb.j(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    wtb.j(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, jqd jqdVar) {
        zzjr.put(cls, jqdVar);
    }

    public static jqd d(Class cls) {
        String str;
        jqd jqdVar = zzjr.get(cls);
        if (jqdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                jqdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (jqdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return jqdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((jqd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        g1e g1eVar = g1e.c;
        g1eVar.getClass();
        return g1eVar.a(getClass()).f(this, (jqd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        g1e g1eVar = g1e.c;
        g1eVar.getClass();
        int e = g1eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        yld.b(this, sb, 0);
        return sb.toString();
    }
}
