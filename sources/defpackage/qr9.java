package defpackage;
public final class qr9 implements yua {
    public static final int g;
    public static final kq9 h;
    public final ncc a;
    public final qr4 b;
    public final tt c;
    public final sr9 d;
    public final vua e;
    public final wx7 f;

    static {
        int i = xy3.d;
        g = (int) xy3.d(i8f.c(24, bz3.HOURS), bz3.SECONDS);
        h = new kq9("com/google/firebase/sessions//");
    }

    public qr9(ncc nccVar, qr4 qr4Var, tt ttVar, sr9 sr9Var, vua vuaVar) {
        nccVar.getClass();
        qr4Var.getClass();
        ttVar.getClass();
        sr9Var.getClass();
        vuaVar.getClass();
        this.a = nccVar;
        this.b = qr4Var;
        this.c = ttVar;
        this.d = sr9Var;
        this.e = vuaVar;
        this.f = new wx7();
    }

    public static String e(String str) {
        kq9 kq9Var = h;
        kq9Var.getClass();
        String replaceAll = kq9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.x13 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr9.a(x13):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final xy3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = xy3.d;
            return new xy3(i8f.c(num.intValue(), bz3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
