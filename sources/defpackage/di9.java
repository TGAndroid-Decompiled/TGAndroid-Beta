package defpackage;
public final class di9 implements aka {
    public static final int g;
    public static final xg9 h;
    public final g0c a;
    public final bm4 b;
    public final qs c;
    public final fi9 d;
    public final xja e;
    public final xp7 f;

    static {
        int i = nu3.d;
        g = (int) nu3.d(zse.c(24, ru3.HOURS), ru3.SECONDS);
        h = new xg9("com/google/firebase/sessions//");
    }

    public di9(g0c g0cVar, bm4 bm4Var, qs qsVar, fi9 fi9Var, xja xjaVar) {
        g0cVar.getClass();
        bm4Var.getClass();
        qsVar.getClass();
        fi9Var.getClass();
        xjaVar.getClass();
        this.a = g0cVar;
        this.b = bm4Var;
        this.c = qsVar;
        this.d = fi9Var;
        this.e = xjaVar;
        this.f = new xp7();
    }

    public static String e(String str) {
        xg9 xg9Var = h;
        xg9Var.getClass();
        String replaceAll = xg9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.gz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di9.a(gz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final nu3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = nu3.d;
            return new nu3(zse.c(num.intValue(), ru3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
