package defpackage;
public abstract class dqe {
    public static jta a;

    public static final void a() {
        try {
            jta jtaVar = a;
            if (jtaVar == null) {
                jtaVar = (jta) ((o83) ((jn4) jm4.c().b(jn4.class))).o.mo22get();
                jtaVar.getClass();
                a = jtaVar;
            }
            if (jtaVar != null) {
                if (jtaVar.i) {
                    if (jtaVar != null) {
                        jtaVar.a();
                        return;
                    } else {
                        ey5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            ey5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
