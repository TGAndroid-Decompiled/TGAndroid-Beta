package defpackage;
public final class h33 implements Runnable {
    public final byte a;
    public final n33 b;

    public h33(n33 n33Var, byte b) {
        this.a = b;
        this.b = n33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n33 n33Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = n33Var.f;
                if (d43Var != null) {
                    d43Var.r(new s23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = n33Var.f;
                if (d43Var2 != null) {
                    d43Var2.r(new s23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
        }
    }
}
