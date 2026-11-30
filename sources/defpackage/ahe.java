package defpackage;
public abstract class ahe {
    public static kma a;

    public static final void a() {
        try {
            kma kmaVar = a;
            if (kmaVar == null) {
                kmaVar = (kma) ((c63) ((gk4) gj4.c().b(gk4.class))).o.mo24get();
                kmaVar.getClass();
                a = kmaVar;
            }
            if (kmaVar != null) {
                if (kmaVar.i) {
                    if (kmaVar != null) {
                        kmaVar.a();
                        return;
                    } else {
                        us5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            us5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
