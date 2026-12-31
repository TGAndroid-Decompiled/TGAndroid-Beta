package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class kwg extends ymg {
    private static Map<Object, kwg> zzjr = new ConcurrentHashMap();
    protected pbh zzjp;
    private int zzjq;

    public kwg() {
        this.zzex = 0;
        this.zzjp = pbh.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, kwg kwgVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(kwgVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            v8f.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    v8f.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, kwg kwgVar) {
        zzjr.put(cls, kwgVar);
    }

    public static kwg d(Class cls) {
        String str;
        kwg kwgVar = zzjr.get(cls);
        if (kwgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                kwgVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                lq3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (kwgVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return kwgVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((kwg) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        f7h f7hVar = f7h.c;
        f7hVar.getClass();
        return f7hVar.a(getClass()).f(this, (kwg) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        f7h f7hVar = f7h.c;
        f7hVar.getClass();
        int e = f7hVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        msg.b(this, sb, 0);
        return sb.toString();
    }
}
