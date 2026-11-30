package defpackage;
public final class ic9 implements nea {
    public static final int g;
    public static final cb9 h;
    public final iub a;
    public final oj4 b;
    public final sr c;
    public final kc9 d;
    public final kea e;
    public final hl7 f;

    static {
        int i = ls3.d;
        g = (int) ls3.d(jme.c(24, ps3.HOURS), ps3.SECONDS);
        h = new cb9("com/google/firebase/sessions//");
    }

    public ic9(iub iubVar, oj4 oj4Var, sr srVar, kc9 kc9Var, kea keaVar) {
        iubVar.getClass();
        oj4Var.getClass();
        srVar.getClass();
        kc9Var.getClass();
        keaVar.getClass();
        this.a = iubVar;
        this.b = oj4Var;
        this.c = srVar;
        this.d = kc9Var;
        this.e = keaVar;
        this.f = new hl7();
    }

    public static String e(String str) {
        cb9 cb9Var = h;
        cb9Var.getClass();
        String replaceAll = cb9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.ix2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic9.a(ix2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final ls3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = ls3.d;
            return new ls3(jme.c(num.intValue(), ps3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
