package defpackage;
public final class qq9 implements yta {
    public static final int g;
    public static final kp9 h;
    public final cbc a;
    public final or4 b;
    public final tt c;
    public final sq9 d;
    public final vta e;
    public final ix7 f;

    static {
        int i = vy3.d;
        g = (int) vy3.d(d7f.c(24, zy3.HOURS), zy3.SECONDS);
        h = new kp9("com/google/firebase/sessions//");
    }

    public qq9(cbc cbcVar, or4 or4Var, tt ttVar, sq9 sq9Var, vta vtaVar) {
        cbcVar.getClass();
        or4Var.getClass();
        ttVar.getClass();
        sq9Var.getClass();
        vtaVar.getClass();
        this.a = cbcVar;
        this.b = or4Var;
        this.c = ttVar;
        this.d = sq9Var;
        this.e = vtaVar;
        this.f = new ix7();
    }

    public static String e(String str) {
        kp9 kp9Var = h;
        kp9Var.getClass();
        String replaceAll = kp9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.v13 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.a(v13):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final vy3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = vy3.d;
            return new vy3(d7f.c(num.intValue(), zy3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
