package defpackage;
public final class sc9 implements tea {
    public static final int g;
    public static final mb9 h;
    public final uub a;
    public final xj4 b;
    public final ss c;
    public final uc9 d;
    public final qea e;
    public final cm7 f;

    static {
        int i = kt3.d;
        g = (int) kt3.d(wme.c(24, ot3.HOURS), ot3.SECONDS);
        h = new mb9("com/google/firebase/sessions//");
    }

    public sc9(uub uubVar, xj4 xj4Var, ss ssVar, uc9 uc9Var, qea qeaVar) {
        uubVar.getClass();
        xj4Var.getClass();
        ssVar.getClass();
        uc9Var.getClass();
        qeaVar.getClass();
        this.a = uubVar;
        this.b = xj4Var;
        this.c = ssVar;
        this.d = uc9Var;
        this.e = qeaVar;
        this.f = new cm7();
    }

    public static String e(String str) {
        mb9 mb9Var = h;
        mb9Var.getClass();
        String replaceAll = mb9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.fy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc9.a(fy2):java.lang.Object");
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
            return new kt3(wme.c(num.intValue(), ot3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
