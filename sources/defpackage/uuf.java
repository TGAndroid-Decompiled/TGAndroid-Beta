package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class uuf extends hlf {
    private static Map<Object, uuf> zzjr = new ConcurrentHashMap();
    protected z9g zzjp;
    private int zzjq;

    public uuf() {
        this.zzex = 0;
        this.zzjp = z9g.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, uuf uufVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(uufVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            zwd.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    zwd.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, uuf uufVar) {
        zzjr.put(cls, uufVar);
    }

    public static uuf d(Class cls) {
        String str;
        uuf uufVar = zzjr.get(cls);
        if (uufVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uufVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (uufVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return uufVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((uuf) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        q5g q5gVar = q5g.c;
        q5gVar.getClass();
        return q5gVar.a(getClass()).f(this, (uuf) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        q5g q5gVar = q5g.c;
        q5gVar.getClass();
        int e = q5gVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        uqf.b(this, sb, 0);
        return sb.toString();
    }
}
