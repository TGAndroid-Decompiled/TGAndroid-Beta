package defpackage;
public final class i90 implements s08 {
    public static final i90 a = new Object();
    public static final lf4 b = new lf4("logSource", h50.o(h50.n(w69.class, new hz(1))));
    public static final lf4 c = new lf4("logEventDropped", h50.o(h50.n(w69.class, new hz(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        wl6 wl6Var = (wl6) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, wl6Var.a);
        t08Var.a(c, wl6Var.b);
    }
}
