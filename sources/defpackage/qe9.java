package defpackage;
public final class qe9 implements uga {
    public static final int g;
    public static final kd9 h;
    public final rwb a;
    public final rk4 b;
    public final rr c;
    public final se9 d;
    public final rga e;
    public final in7 f;

    static {
        int i = jt3.d;
        g = (int) jt3.d(jpe.c(24, nt3.HOURS), nt3.SECONDS);
        h = new kd9("com/google/firebase/sessions//");
    }

    public qe9(rwb rwbVar, rk4 rk4Var, rr rrVar, se9 se9Var, rga rgaVar) {
        rwbVar.getClass();
        rk4Var.getClass();
        rrVar.getClass();
        se9Var.getClass();
        rgaVar.getClass();
        this.a = rwbVar;
        this.b = rk4Var;
        this.c = rrVar;
        this.d = se9Var;
        this.e = rgaVar;
        this.f = new in7();
    }

    public static String e(String str) {
        kd9 kd9Var = h;
        kd9Var.getClass();
        String replaceAll = kd9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.dy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe9.a(dy2):java.lang.Object");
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
            return new jt3(jpe.c(num.intValue(), nt3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
