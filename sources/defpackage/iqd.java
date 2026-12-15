package defpackage;
public abstract class iqd {
    public static final bl9 a = new bl9("COMPLETING_ALREADY", (byte) 1);
    public static final bl9 b = new bl9("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final bl9 c = new bl9("COMPLETING_RETRY", (byte) 1);
    public static final bl9 d = new bl9("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final bl9 e = new bl9("SEALED", (byte) 1);
    public static final r54 f = new r54(false);
    public static final r54 g = new r54(true);

    public static final Object a(Object obj) {
        uv5 uv5Var;
        if (obj instanceof uv5) {
            uv5Var = (uv5) obj;
        } else {
            uv5Var = null;
        }
        if (uv5Var != null) {
            return uv5Var.a;
        }
        return obj;
    }
}
