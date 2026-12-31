package defpackage;
public final class ne9 implements qfa {
    public static final int g;
    public static final hd9 h;
    public final qye a;
    public final al4 b;
    public final ft c;
    public final pe9 d;
    public final nfa e;
    public final on7 f;

    static {
        int i = bu3.d;
        g = (int) bu3.d(lvh.c(24, fu3.HOURS), fu3.SECONDS);
        h = new hd9("com/google/firebase/sessions//");
    }

    public ne9(qye qyeVar, al4 al4Var, ft ftVar, pe9 pe9Var, nfa nfaVar) {
        qyeVar.getClass();
        al4Var.getClass();
        ftVar.getClass();
        pe9Var.getClass();
        nfaVar.getClass();
        this.a = qyeVar;
        this.b = al4Var;
        this.c = ftVar;
        this.d = pe9Var;
        this.e = nfaVar;
        this.f = new on7();
    }

    public static String e(String str) {
        hd9 hd9Var = h;
        hd9Var.getClass();
        String replaceAll = hd9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.hx2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne9.a(hx2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final bu3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = bu3.d;
            return new bu3(lvh.c(num.intValue(), fu3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
