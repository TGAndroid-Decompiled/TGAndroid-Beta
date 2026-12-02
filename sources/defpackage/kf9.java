package defpackage;
public final class kf9 implements nha {
    public static final int g;
    public static final ee9 h;
    public final pxb a;
    public final ll4 b;
    public final es c;
    public final mf9 d;
    public final kha e;
    public final zn7 f;

    static {
        int i = du3.d;
        g = (int) du3.d(mqe.c(24, hu3.HOURS), hu3.SECONDS);
        h = new ee9("com/google/firebase/sessions//");
    }

    public kf9(pxb pxbVar, ll4 ll4Var, es esVar, mf9 mf9Var, kha khaVar) {
        pxbVar.getClass();
        ll4Var.getClass();
        esVar.getClass();
        mf9Var.getClass();
        khaVar.getClass();
        this.a = pxbVar;
        this.b = ll4Var;
        this.c = esVar;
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
    public final java.lang.Object a(defpackage.wy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf9.a(wy2):java.lang.Object");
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
            return new du3(mqe.c(num.intValue(), hu3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
