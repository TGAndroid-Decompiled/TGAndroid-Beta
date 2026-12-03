package defpackage;
public abstract class vld {
    public static final ju5 a = new ju5("COMPLETING_ALREADY");
    public static final ju5 b = new ju5("COMPLETING_WAITING_CHILDREN");
    public static final ju5 c = new ju5("COMPLETING_RETRY");
    public static final ju5 d = new ju5("TOO_LATE_TO_CANCEL");
    public static final ju5 e = new ju5("SEALED");
    public static final u44 f = new u44(false);
    public static final u44 g = new u44(true);

    public static final Object a(Object obj) {
        dt5 dt5Var;
        if (obj instanceof dt5) {
            dt5Var = (dt5) obj;
        } else {
            dt5Var = null;
        }
        if (dt5Var != null) {
            return dt5Var.a;
        }
        return obj;
    }
}
