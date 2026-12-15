package defpackage;
public final class cj9 implements jla {
    public static final int g;
    public static final wh9 h;
    public final d2c a;
    public final sm4 b;
    public final rs c;
    public final ej9 d;
    public final gla e;
    public final mq7 f;

    static {
        int i = cv3.d;
        g = (int) cv3.d(eve.c(24, gv3.HOURS), gv3.SECONDS);
        h = new wh9("com/google/firebase/sessions//");
    }

    public cj9(d2c d2cVar, sm4 sm4Var, rs rsVar, ej9 ej9Var, gla glaVar) {
        d2cVar.getClass();
        sm4Var.getClass();
        rsVar.getClass();
        ej9Var.getClass();
        glaVar.getClass();
        this.a = d2cVar;
        this.b = sm4Var;
        this.c = rsVar;
        this.d = ej9Var;
        this.e = glaVar;
        this.f = new mq7();
    }

    public static String e(String str) {
        wh9 wh9Var = h;
        wh9Var.getClass();
        String replaceAll = wh9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.qz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj9.a(qz2):java.lang.Object");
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
            return new cv3(eve.c(num.intValue(), gv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
