package defpackage;
public final class g33 implements Runnable {
    public final byte a;
    public final m33 b;

    public g33(m33 m33Var, byte b) {
        this.a = b;
        this.b = m33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m33 m33Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = m33Var.f;
                if (c43Var != null) {
                    c43Var.r(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = m33Var.f;
                if (c43Var2 != null) {
                    c43Var2.r(new r23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
        }
    }
}
