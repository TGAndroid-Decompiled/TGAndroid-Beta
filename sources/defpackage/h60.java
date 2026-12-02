package defpackage;
public final class h60 implements xv7 {
    public static final h60 a = new Object();
    public static final ld4 b = ld4.c("clearBlob");
    public static final ld4 c = ld4.c("encryptedBlob");

    @Override
    public final void a(Object obj, Object obj2) {
        g94 g94Var = (g94) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((qa0) g94Var).a);
        yv7Var.a(c, ((qa0) g94Var).b);
    }
}
