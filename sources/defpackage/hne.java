package defpackage;
public abstract class hne {
    public static hra a;

    public static final void a() {
        try {
            hra hraVar = a;
            if (hraVar == null) {
                hraVar = (hra) ((w73) ((om4) ol4.c().b(om4.class))).o.mo0get();
                hraVar.getClass();
                a = hraVar;
            }
            if (hraVar != null) {
                if (hraVar.i) {
                    if (hraVar != null) {
                        hraVar.a();
                        return;
                    } else {
                        dw5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            dw5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
