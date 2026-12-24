package defpackage;
public final class a43 implements Runnable {
    public final byte a;
    public final g43 b;

    public a43(g43 g43Var, byte b) {
        this.a = b;
        this.b = g43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g43 g43Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = g43Var.f;
                if (w43Var != null) {
                    w43Var.b(new k33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = g43Var.f;
                if (w43Var2 != null) {
                    w43Var2.b(new k33("No provider data returned.", (byte) 2));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
        }
    }
}
