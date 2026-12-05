package defpackage;
public final class pg9 implements uia {
    public static final int g;
    public static final jf9 h;
    public final fzb a;
    public final vl4 b;
    public final fs c;
    public final rg9 d;
    public final ria e;
    public final ko7 f;

    static {
        int i = fu3.d;
        g = (int) fu3.d(bse.c(24, ju3.HOURS), ju3.SECONDS);
        h = new jf9("com/google/firebase/sessions//");
    }

    public pg9(fzb fzbVar, vl4 vl4Var, fs fsVar, rg9 rg9Var, ria riaVar) {
        fzbVar.getClass();
        vl4Var.getClass();
        fsVar.getClass();
        rg9Var.getClass();
        riaVar.getClass();
        this.a = fzbVar;
        this.b = vl4Var;
        this.c = fsVar;
        this.d = rg9Var;
        this.e = riaVar;
        this.f = new ko7();
    }

    public static String e(String str) {
        jf9 jf9Var = h;
        jf9Var.getClass();
        String replaceAll = jf9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.wy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg9.a(wy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final fu3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = fu3.d;
            return new fu3(bse.c(num.intValue(), ju3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
