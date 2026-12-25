package defpackage;
public abstract class a3f {
    public static s1b a;

    public static final void a() {
        try {
            s1b s1bVar = a;
            if (s1bVar == null) {
                s1bVar = (s1b) ((wa3) ((fs4) fr4.c().b(fs4.class))).o.mo24get();
                s1bVar.getClass();
                a = s1bVar;
            }
            if (s1bVar != null) {
                if (s1bVar.i) {
                    if (s1bVar != null) {
                        s1bVar.a();
                        return;
                    } else {
                        n46.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            n46.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
