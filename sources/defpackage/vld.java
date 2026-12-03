package defpackage;
public abstract class vld {
    public static final hu5 a = new hu5("COMPLETING_ALREADY");
    public static final hu5 b = new hu5("COMPLETING_WAITING_CHILDREN");
    public static final hu5 c = new hu5("COMPLETING_RETRY");
    public static final hu5 d = new hu5("TOO_LATE_TO_CANCEL");
    public static final hu5 e = new hu5("SEALED");
    public static final t44 f = new t44(false);
    public static final t44 g = new t44(true);

    public static final Object a(Object obj) {
        bt5 bt5Var;
        if (obj instanceof bt5) {
            bt5Var = (bt5) obj;
        } else {
            bt5Var = null;
        }
        if (bt5Var != null) {
            return bt5Var.a;
        }
        return obj;
    }
}
