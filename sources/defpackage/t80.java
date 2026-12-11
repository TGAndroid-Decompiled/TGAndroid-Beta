package defpackage;
public final class t80 implements fy7 {
    public static final t80 a = new Object();
    public static final be4 b = new be4("currentCacheSizeBytes", j10.n(j10.m(n49.class, new sy(1))));
    public static final be4 c = new be4("maxCacheSizeBytes", j10.n(j10.m(n49.class, new sy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        ldb ldbVar = (ldb) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.g(b, ldbVar.a);
        gy7Var.g(c, ldbVar.b);
    }
}
