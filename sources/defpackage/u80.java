package defpackage;
public final class u80 implements gz7 {
    public static final u80 a = new Object();
    public static final se4 b = new se4("currentCacheSizeBytes", o40.o(o40.n(t59.class, new ty(1))));
    public static final se4 c = new se4("maxCacheSizeBytes", o40.o(o40.n(t59.class, new ty(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        cfb cfbVar = (cfb) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, cfbVar.a);
        hz7Var.g(c, cfbVar.b);
    }
}
