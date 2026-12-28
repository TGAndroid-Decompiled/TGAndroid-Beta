package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class blg extends pbg {
    private static Map<Object, blg> zzjr = new ConcurrentHashMap();
    protected h0h zzjp;
    private int zzjq;

    public blg() {
        this.zzex = 0;
        this.zzjp = h0h.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, blg blgVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(blgVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            wte.i(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    wte.i(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, blg blgVar) {
        zzjr.put(cls, blgVar);
    }

    public static blg d(Class cls) {
        String str;
        blg blgVar = zzjr.get(cls);
        if (blgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                blgVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                as3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (blgVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return blgVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((blg) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        xvg xvgVar = xvg.c;
        xvgVar.getClass();
        return xvgVar.a(getClass()).f(this, (blg) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        xvg xvgVar = xvg.c;
        xvgVar.getClass();
        int e = xvgVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        chg.b(this, sb, 0);
        return sb.toString();
    }
}
