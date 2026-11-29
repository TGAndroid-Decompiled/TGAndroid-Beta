package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class vqd extends ihd {
    private static Map<Object, vqd> zzjr = new ConcurrentHashMap();
    protected d6e zzjp;
    private int zzjq;

    public vqd() {
        this.zzex = 0;
        this.zzjp = d6e.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, vqd vqdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(vqdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            okb.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    okb.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, vqd vqdVar) {
        zzjr.put(cls, vqdVar);
    }

    public static vqd d(Class cls) {
        String str;
        vqd vqdVar = zzjr.get(cls);
        if (vqdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vqdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (vqdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return vqdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((vqd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        t1e t1eVar = t1e.c;
        t1eVar.getClass();
        return t1eVar.a(getClass()).f(this, (vqd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        t1e t1eVar = t1e.c;
        t1eVar.getClass();
        int e = t1eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        lmd.b(this, sb, 0);
        return sb.toString();
    }
}
