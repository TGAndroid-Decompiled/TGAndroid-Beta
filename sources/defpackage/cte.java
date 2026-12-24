package defpackage;
public abstract class cte {
    public static cva a;

    public static final void a() {
        try {
            cva cvaVar = a;
            if (cvaVar == null) {
                cvaVar = (cva) ((j83) ((dn4) dm4.c().b(dn4.class))).o.mo8get();
                cvaVar.getClass();
                a = cvaVar;
            }
            if (cvaVar != null) {
                if (cvaVar.i) {
                    if (cvaVar != null) {
                        cvaVar.a();
                        return;
                    } else {
                        ry5.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            ry5.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}
