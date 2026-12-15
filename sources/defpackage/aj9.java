package defpackage;
public final class aj9 implements hla {
    public static final int g;
    public static final uh9 h;
    public final b2c a;
    public final sm4 b;
    public final rs c;
    public final cj9 d;
    public final ela e;
    public final kq7 f;

    static {
        int i = cv3.d;
        g = (int) cv3.d(cve.c(24, gv3.HOURS), gv3.SECONDS);
        h = new uh9("com/google/firebase/sessions//");
    }

    public aj9(b2c b2cVar, sm4 sm4Var, rs rsVar, cj9 cj9Var, ela elaVar) {
        b2cVar.getClass();
        sm4Var.getClass();
        rsVar.getClass();
        cj9Var.getClass();
        elaVar.getClass();
        this.a = b2cVar;
        this.b = sm4Var;
        this.c = rsVar;
        this.d = cj9Var;
        this.e = elaVar;
        this.f = new kq7();
    }

    public static String e(String str) {
        uh9 uh9Var = h;
        uh9Var.getClass();
        String replaceAll = uh9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.qz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj9.a(qz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final cv3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = cv3.d;
            return new cv3(cve.c(num.intValue(), gv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
