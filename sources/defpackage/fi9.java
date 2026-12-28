package defpackage;
public final class fi9 implements gka {
    public static final int g;
    public static final zg9 h;
    public final tme a;
    public final mn4 b;
    public final dt c;
    public final hi9 d;
    public final dka e;
    public final oq7 f;

    static {
        int i = qv3.d;
        g = (int) qv3.d(rih.c(24, uv3.HOURS), uv3.SECONDS);
        h = new zg9("com/google/firebase/sessions//");
    }

    public fi9(tme tmeVar, mn4 mn4Var, dt dtVar, hi9 hi9Var, dka dkaVar) {
        tmeVar.getClass();
        mn4Var.getClass();
        dtVar.getClass();
        hi9Var.getClass();
        dkaVar.getClass();
        this.a = tmeVar;
        this.b = mn4Var;
        this.c = dtVar;
        this.d = hi9Var;
        this.e = dkaVar;
        this.f = new oq7();
    }

    public static String e(String str) {
        zg9 zg9Var = h;
        zg9Var.getClass();
        String replaceAll = zg9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.uy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi9.a(uy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final qv3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = qv3.d;
            return new qv3(rih.c(num.intValue(), uv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
