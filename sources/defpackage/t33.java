package defpackage;
public final class t33 implements Runnable {
    public final byte a;
    public final z33 b;

    public t33(z33 z33Var, byte b) {
        this.a = b;
        this.b = z33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z33 z33Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = z33Var.f;
                if (p43Var != null) {
                    p43Var.F(new c33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = z33Var.f;
                if (p43Var2 != null) {
                    p43Var2.F(new c33("No provider data returned.", (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
        }
    }
}
