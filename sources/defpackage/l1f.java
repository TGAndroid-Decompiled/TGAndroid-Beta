package defpackage;
public abstract class l1f {
    public static e1b a;

    public static final void a() {
        try {
            e1b e1bVar = a;
            if (e1bVar == null) {
                e1bVar = (e1b) ((u93) ((ar4) aq4.c().b(ar4.class))).o.mo4get();
                e1bVar.getClass();
                a = e1bVar;
            }
            if (e1bVar != null) {
                if (e1bVar.i) {
                    if (e1bVar != null) {
                        e1bVar.a();
                        return;
                    } else {
                        j36.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            j36.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
