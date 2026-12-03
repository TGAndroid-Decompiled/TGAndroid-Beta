package defpackage;
public final class i80 implements wv7 {
    public static final i80 a = new Object();
    public static final kd4 b = new kd4("currentCacheSizeBytes", z00.n(z00.m(w19.class, new iy(1))));
    public static final kd4 c = new kd4("maxCacheSizeBytes", z00.n(z00.m(w19.class, new iy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        wab wabVar = (wab) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, wabVar.a);
        xv7Var.g(c, wabVar.b);
    }
}
