package defpackage;
public abstract class nle {
    public static npa a;

    public static final void a() {
        try {
            npa npaVar = a;
            if (npaVar == null) {
                npaVar = (npa) ((s73) ((dm4) cl4.c().b(dm4.class))).o.mo11get();
                npaVar.getClass();
                a = npaVar;
            }
            if (npaVar != null) {
                if (npaVar.i) {
                    if (npaVar != null) {
                        npaVar.a();
                        return;
                    } else {
                        pv5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            pv5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
