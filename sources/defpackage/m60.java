package defpackage;
public final class m60 implements xv7 {
    public static final m60 a = new Object();
    public static final ld4 b = ld4.c("networkType");
    public static final ld4 c = ld4.c("mobileSubtype");

    @Override
    public final void a(Object obj, Object obj2) {
        jp7 jp7Var = (jp7) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((cb0) jp7Var).a);
        yv7Var.a(c, ((cb0) jp7Var).b);
    }
}
