package defpackage;
public final class ah9 implements fja {
    public static final int g;
    public static final tf9 h;
    public final mzb a;
    public final xl4 b;
    public final ks c;
    public final ch9 d;
    public final cja e;
    public final qo7 f;

    static {
        int i = ju3.d;
        g = (int) ju3.d(gse.c(24, nu3.HOURS), nu3.SECONDS);
        h = new tf9("com/google/firebase/sessions//");
    }

    public ah9(mzb mzbVar, xl4 xl4Var, ks ksVar, ch9 ch9Var, cja cjaVar) {
        mzbVar.getClass();
        xl4Var.getClass();
        ksVar.getClass();
        ch9Var.getClass();
        cjaVar.getClass();
        this.a = mzbVar;
        this.b = xl4Var;
        this.c = ksVar;
        this.d = ch9Var;
        this.e = cjaVar;
        this.f = new qo7();
    }

    public static String e(String str) {
        tf9 tf9Var = h;
        tf9Var.getClass();
        String replaceAll = tf9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.bz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah9.a(bz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final ju3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = ju3.d;
            return new ju3(gse.c(num.intValue(), nu3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
