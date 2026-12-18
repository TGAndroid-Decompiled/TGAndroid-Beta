package defpackage;
public abstract class asf {
    public static xof a;

    public static synchronized grf a(kqf kqfVar) {
        grf grfVar;
        synchronized (asf.class) {
            xof xofVar = a;
            if (xofVar == null) {
                xofVar = new xof((byte) 1);
                a = xofVar;
            }
            grfVar = (grf) xofVar.c(kqfVar);
        }
        return grfVar;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }
}
