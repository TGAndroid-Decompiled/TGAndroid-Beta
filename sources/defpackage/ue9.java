package defpackage;
public final class ue9 implements yga {
    public static final int g;
    public static final od9 h;
    public final wwb a;
    public final rk4 b;
    public final rr c;
    public final we9 d;
    public final vga e;
    public final jn7 f;

    static {
        int i = jt3.d;
        g = (int) jt3.d(npe.c(24, nt3.HOURS), nt3.SECONDS);
        h = new od9("com/google/firebase/sessions//");
    }

    public ue9(wwb wwbVar, rk4 rk4Var, rr rrVar, we9 we9Var, vga vgaVar) {
        wwbVar.getClass();
        rk4Var.getClass();
        rrVar.getClass();
        we9Var.getClass();
        vgaVar.getClass();
        this.a = wwbVar;
        this.b = rk4Var;
        this.c = rrVar;
        this.d = we9Var;
        this.e = vgaVar;
        this.f = new jn7();
    }

    public static String e(String str) {
        od9 od9Var = h;
        od9Var.getClass();
        String replaceAll = od9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.dy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue9.a(dy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final jt3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = jt3.d;
            return new jt3(npe.c(num.intValue(), nt3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
