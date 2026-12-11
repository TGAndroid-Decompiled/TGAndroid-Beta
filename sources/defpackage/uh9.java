package defpackage;
public final class uh9 implements tja {
    public static final int g;
    public static final og9 h;
    public final b0c a;
    public final bm4 b;
    public final qs c;
    public final wh9 d;
    public final qja e;
    public final kp7 f;

    static {
        int i = lu3.d;
        g = (int) lu3.d(rse.c(24, pu3.HOURS), pu3.SECONDS);
        h = new og9("com/google/firebase/sessions//");
    }

    public uh9(b0c b0cVar, bm4 bm4Var, qs qsVar, wh9 wh9Var, qja qjaVar) {
        b0cVar.getClass();
        bm4Var.getClass();
        qsVar.getClass();
        wh9Var.getClass();
        qjaVar.getClass();
        this.a = b0cVar;
        this.b = bm4Var;
        this.c = qsVar;
        this.d = wh9Var;
        this.e = qjaVar;
        this.f = new kp7();
    }

    public static String e(String str) {
        og9 og9Var = h;
        og9Var.getClass();
        String replaceAll = og9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.dz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh9.a(dz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final lu3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = lu3.d;
            return new lu3(rse.c(num.intValue(), pu3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
