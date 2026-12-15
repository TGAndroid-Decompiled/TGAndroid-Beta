package defpackage;
public abstract class fqe {
    public static lta a;

    public static final void a() {
        try {
            lta ltaVar = a;
            if (ltaVar == null) {
                ltaVar = (lta) ((o83) ((jn4) jm4.c().b(jn4.class))).o.mo22get();
                ltaVar.getClass();
                a = ltaVar;
            }
            if (ltaVar != null) {
                if (ltaVar.i) {
                    if (ltaVar != null) {
                        ltaVar.a();
                        return;
                    } else {
                        gy5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            gy5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
