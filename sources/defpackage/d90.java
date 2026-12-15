package defpackage;
public final class d90 implements gz7 {
    public static final d90 a = new Object();
    public static final se4 b = se4.c("eventType");
    public static final se4 c = se4.c("sessionData");
    public static final se4 d = se4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        aja ajaVar = (aja) obj;
        hz7 hz7Var = (hz7) obj2;
        ajaVar.getClass();
        hz7Var.a(b, i84.SESSION_START);
        hz7Var.a(c, ajaVar.a);
        hz7Var.a(d, ajaVar.b);
    }
}
