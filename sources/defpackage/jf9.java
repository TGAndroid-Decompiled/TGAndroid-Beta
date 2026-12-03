package defpackage;
public final class jf9 implements mha {
    public static final int g;
    public static final de9 h;
    public final oxb a;
    public final kl4 b;
    public final es c;
    public final lf9 d;
    public final jha e;
    public final yn7 f;

    static {
        int i = du3.d;
        g = (int) du3.d(lqe.c(24, hu3.HOURS), hu3.SECONDS);
        h = new de9("com/google/firebase/sessions//");
    }

    public jf9(oxb oxbVar, kl4 kl4Var, es esVar, lf9 lf9Var, jha jhaVar) {
        oxbVar.getClass();
        kl4Var.getClass();
        esVar.getClass();
        lf9Var.getClass();
        jhaVar.getClass();
        this.a = oxbVar;
        this.b = kl4Var;
        this.c = esVar;
        this.d = lf9Var;
        this.e = jhaVar;
        this.f = new yn7();
    }

    public static String e(String str) {
        de9 de9Var = h;
        de9Var.getClass();
        String replaceAll = de9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.wy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf9.a(wy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final du3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = du3.d;
            return new du3(lqe.c(num.intValue(), hu3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
