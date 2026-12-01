package defpackage;
public abstract class nke {
    public static xoa a;

    public static final void a() {
        try {
            xoa xoaVar = a;
            if (xoaVar == null) {
                xoaVar = (xoa) ((z63) ((il4) ik4.c().b(il4.class))).o.mo15get();
                xoaVar.getClass();
                a = xoaVar;
            }
            if (xoaVar != null) {
                if (xoaVar.i) {
                    if (xoaVar != null) {
                        xoaVar.a();
                        return;
                    } else {
                        vu5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            vu5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
