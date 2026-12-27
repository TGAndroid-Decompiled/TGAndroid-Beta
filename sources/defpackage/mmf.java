package defpackage;
public abstract class mmf {
    public static final dy2 a = new dy2("COMPLETING_ALREADY", (byte) 3);
    public static final dy2 b = new dy2("COMPLETING_WAITING_CHILDREN", (byte) 3);
    public static final dy2 c = new dy2("COMPLETING_RETRY", (byte) 3);
    public static final dy2 d = new dy2("TOO_LATE_TO_CANCEL", (byte) 3);
    public static final dy2 e = new dy2("SEALED", (byte) 3);
    public static final l94 f = new l94(false);
    public static final l94 g = new l94(true);

    public static final Object a(Object obj) {
        o16 o16Var;
        if (obj instanceof o16) {
            o16Var = (o16) obj;
        } else {
            o16Var = null;
        }
        if (o16Var != null) {
            return o16Var.a;
        }
        return obj;
    }
}
