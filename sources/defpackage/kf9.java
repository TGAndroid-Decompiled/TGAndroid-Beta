package defpackage;
public final class kf9 implements nha {
    public static final int g;
    public static final ee9 h;
    public final oxb a;
    public final ll4 b;
    public final fs c;
    public final mf9 d;
    public final kha e;
    public final zn7 f;

    static {
        int i = eu3.d;
        g = (int) eu3.d(lqe.c(24, iu3.HOURS), iu3.SECONDS);
        h = new ee9("com/google/firebase/sessions//");
    }

    public kf9(oxb oxbVar, ll4 ll4Var, fs fsVar, mf9 mf9Var, kha khaVar) {
        oxbVar.getClass();
        ll4Var.getClass();
        fsVar.getClass();
        mf9Var.getClass();
        khaVar.getClass();
        this.a = oxbVar;
        this.b = ll4Var;
        this.c = fsVar;
        this.d = mf9Var;
        this.e = khaVar;
        this.f = new zn7();
    }

    public static String e(String str) {
        ee9 ee9Var = h;
        ee9Var.getClass();
        String replaceAll = ee9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.xy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf9.a(xy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final eu3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = eu3.d;
            return new eu3(lqe.c(num.intValue(), iu3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
