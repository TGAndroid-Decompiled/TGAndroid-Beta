package defpackage;
public final class te9 implements xga {
    public static final int g;
    public static final nd9 h;
    public final uwb a;
    public final rk4 b;
    public final rr c;
    public final ve9 d;
    public final uga e;
    public final jn7 f;

    static {
        int i = kt3.d;
        g = (int) kt3.d(mpe.c(24, ot3.HOURS), ot3.SECONDS);
        h = new nd9("com/google/firebase/sessions//");
    }

    public te9(uwb uwbVar, rk4 rk4Var, rr rrVar, ve9 ve9Var, uga ugaVar) {
        uwbVar.getClass();
        rk4Var.getClass();
        rrVar.getClass();
        ve9Var.getClass();
        ugaVar.getClass();
        this.a = uwbVar;
        this.b = rk4Var;
        this.c = rrVar;
        this.d = ve9Var;
        this.e = ugaVar;
        this.f = new jn7();
    }

    public static String e(String str) {
        nd9 nd9Var = h;
        nd9Var.getClass();
        String replaceAll = nd9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.dy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te9.a(dy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final kt3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = kt3.d;
            return new kt3(mpe.c(num.intValue(), ot3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
