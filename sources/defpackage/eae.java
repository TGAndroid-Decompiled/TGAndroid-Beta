package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class eae extends r0e {
    private static Map<Object, eae> zzjr = new ConcurrentHashMap();
    protected kpe zzjp;
    private int zzjq;

    public eae() {
        this.zzex = 0;
        this.zzjp = kpe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, eae eaeVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(eaeVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            qac.h(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    qac.h(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, eae eaeVar) {
        zzjr.put(cls, eaeVar);
    }

    public static eae d(Class cls) {
        String str;
        eae eaeVar = zzjr.get(cls);
        if (eaeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                eaeVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                fv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (eaeVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return eaeVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((eae) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        ble bleVar = ble.c;
        bleVar.getClass();
        return bleVar.a(getClass()).f(this, (eae) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        ble bleVar = ble.c;
        bleVar.getClass();
        int e = bleVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        e6e.b(this, sb, 0);
        return sb.toString();
    }
}
