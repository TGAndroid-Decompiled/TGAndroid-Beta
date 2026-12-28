package defpackage;
public final class i33 implements Runnable {
    public final byte a;
    public final m33 b;
    public final s23 c;

    public i33(m33 m33Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = m33Var;
        this.c = s23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        m33 m33Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = m33Var.f;
                if (c43Var != null) {
                    c43Var.r(obj);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = m33Var.f;
                if (c43Var2 != null) {
                    if (obj == null) {
                        obj = new r23("No provider data returned", (byte) 2);
                    }
                    c43Var2.r(obj);
                    return;
                }
                uy5.f("callback");
                throw null;
        }
    }
}
