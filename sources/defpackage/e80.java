package defpackage;
public final class e80 implements gv7 {
    public static final e80 a = new Object();
    public static final qc4 b = qc4.c("eventType");
    public static final qc4 c = qc4.c("sessionData");
    public static final qc4 d = qc4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        rea reaVar = (rea) obj;
        hv7 hv7Var = (hv7) obj2;
        reaVar.getClass();
        hv7Var.a(b, q64.SESSION_START);
        hv7Var.a(c, reaVar.a);
        hv7Var.a(d, reaVar.b);
    }
}
