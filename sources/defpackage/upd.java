package defpackage;
public abstract class upd {
    public static final vk9 a = new vk9("COMPLETING_ALREADY", (byte) 1);
    public static final vk9 b = new vk9("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final vk9 c = new vk9("COMPLETING_RETRY", (byte) 1);
    public static final vk9 d = new vk9("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final vk9 e = new vk9("SEALED", (byte) 1);
    public static final o54 f = new o54(false);
    public static final o54 g = new o54(true);

    public static final Object a(Object obj) {
        pv5 pv5Var;
        if (obj instanceof pv5) {
            pv5Var = (pv5) obj;
        } else {
            pv5Var = null;
        }
        if (pv5Var != null) {
            return pv5Var.a;
        }
        return obj;
    }
}
