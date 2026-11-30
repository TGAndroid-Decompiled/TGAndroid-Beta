package defpackage;
public final class pd9 implements tfa {
    public static final int g;
    public static final jc9 h;
    public final pvb a;
    public final vj4 b;
    public final sr c;
    public final rd9 d;
    public final qfa e;
    public final jm7 f;

    static {
        int i = ps3.d;
        g = (int) ps3.d(goe.c(24, ts3.HOURS), ts3.SECONDS);
        h = new jc9("com/google/firebase/sessions//");
    }

    public pd9(pvb pvbVar, vj4 vj4Var, sr srVar, rd9 rd9Var, qfa qfaVar) {
        pvbVar.getClass();
        vj4Var.getClass();
        srVar.getClass();
        rd9Var.getClass();
        qfaVar.getClass();
        this.a = pvbVar;
        this.b = vj4Var;
        this.c = srVar;
        this.d = rd9Var;
        this.e = qfaVar;
        this.f = new jm7();
    }

    public static String e(String str) {
        jc9 jc9Var = h;
        jc9Var.getClass();
        String replaceAll = jc9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.kx2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd9.a(kx2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final ps3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = ps3.d;
            return new ps3(goe.c(num.intValue(), ts3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
