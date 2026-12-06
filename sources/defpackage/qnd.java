package defpackage;
public abstract class qnd {
    public static final xu5 a = new xu5("COMPLETING_ALREADY");
    public static final xu5 b = new xu5("COMPLETING_WAITING_CHILDREN");
    public static final xu5 c = new xu5("COMPLETING_RETRY");
    public static final xu5 d = new xu5("TOO_LATE_TO_CANCEL");
    public static final xu5 e = new xu5("SEALED");
    public static final y44 f = new y44(false);
    public static final y44 g = new y44(true);

    public static final Object a(Object obj) {
        rt5 rt5Var;
        if (obj instanceof rt5) {
            rt5Var = (rt5) obj;
        } else {
            rt5Var = null;
        }
        if (rt5Var != null) {
            return rt5Var.a;
        }
        return obj;
    }
}
