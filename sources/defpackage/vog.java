package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class vog extends jfg {
    private static Map<Object, vog> zzjr = new ConcurrentHashMap();
    protected b4h zzjp;
    private int zzjq;

    public vog() {
        this.zzex = 0;
        this.zzjp = b4h.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, vog vogVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(vogVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            cze.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    cze.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, vog vogVar) {
        zzjr.put(cls, vogVar);
    }

    public static vog d(Class cls) {
        String str;
        vog vogVar = zzjr.get(cls);
        if (vogVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vogVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                bs3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (vogVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return vogVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((vog) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        rzg rzgVar = rzg.c;
        rzgVar.getClass();
        return rzgVar.a(getClass()).f(this, (vog) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        rzg rzgVar = rzg.c;
        rzgVar.getClass();
        int e = rzgVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        vkg.b(this, sb, 0);
        return sb.toString();
    }
}
