package defpackage;
public final class l9f implements xv7 {
    public static final l9f a = new Object();
    public static final ld4 b = new ld4("isForegroundConfidenceMaskEnabled", z00.n(utb.p(qtd.class, new lrd(1))));
    public static final ld4 c = new ld4("isForegroundBitmapEnabled", z00.n(utb.p(qtd.class, new lrd(2))));
    public static final ld4 d = new ld4("isMultipleSubjectsEnabled", z00.n(utb.p(qtd.class, new lrd(3))));
    public static final ld4 e = new ld4("isSubjectConfidenceMaskEnabled", z00.n(utb.p(qtd.class, new lrd(4))));
    public static final ld4 f = new ld4("isSubjectBitmapEnabled", z00.n(utb.p(qtd.class, new lrd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        wnf wnfVar = (wnf) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, wnfVar.a);
        yv7Var.a(c, wnfVar.b);
        yv7Var.a(d, wnfVar.c);
        yv7Var.a(e, wnfVar.d);
        yv7Var.a(f, wnfVar.e);
    }
}
