package defpackage;
public final class kr9 implements qua {
    public static final int g;
    public static final eq9 h;
    public final rvd a;
    public final hr4 b;
    public final rt c;
    public final mr9 d;
    public final nua e;
    public final sx7 f;

    static {
        int i = ry3.d;
        g = (int) ry3.d(srg.c(24, vy3.HOURS), vy3.SECONDS);
        h = new eq9("com/google/firebase/sessions//");
    }

    public kr9(rvd rvdVar, hr4 hr4Var, rt rtVar, mr9 mr9Var, nua nuaVar) {
        rvdVar.getClass();
        hr4Var.getClass();
        rtVar.getClass();
        mr9Var.getClass();
        nuaVar.getClass();
        this.a = rvdVar;
        this.b = hr4Var;
        this.c = rtVar;
        this.d = mr9Var;
        this.e = nuaVar;
        this.f = new sx7();
    }

    public static String e(String str) {
        eq9 eq9Var = h;
        eq9Var.getClass();
        String replaceAll = eq9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.p13 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr9.a(p13):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final ry3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = ry3.d;
            return new ry3(srg.c(num.intValue(), vy3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
