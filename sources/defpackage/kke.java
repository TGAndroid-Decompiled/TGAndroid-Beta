package defpackage;
public abstract class kke {
    public static uoa a;

    public static final void a() {
        try {
            uoa uoaVar = a;
            if (uoaVar == null) {
                uoaVar = (uoa) ((z63) ((il4) ik4.c().b(il4.class))).o.mo14get();
                uoaVar.getClass();
                a = uoaVar;
            }
            if (uoaVar != null) {
                if (uoaVar.i) {
                    if (uoaVar != null) {
                        uoaVar.a();
                        return;
                    } else {
                        uu5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            uu5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
