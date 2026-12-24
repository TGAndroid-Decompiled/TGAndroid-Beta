package defpackage;
public abstract class ltd {
    public static final kf3 a = new kf3("COMPLETING_ALREADY", (byte) 2);
    public static final kf3 b = new kf3("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final kf3 c = new kf3("COMPLETING_RETRY", (byte) 2);
    public static final kf3 d = new kf3("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final kf3 e = new kf3("SEALED", (byte) 2);
    public static final p54 f = new p54(false);
    public static final p54 g = new p54(true);

    public static final Object a(Object obj) {
        ew5 ew5Var;
        if (obj instanceof ew5) {
            ew5Var = (ew5) obj;
        } else {
            ew5Var = null;
        }
        if (ew5Var != null) {
            return ew5Var.a;
        }
        return obj;
    }
}
