package defpackage;
public final class j63 implements Runnable {
    public final byte a;
    public final p63 b;

    public j63(p63 p63Var, byte b) {
        this.a = b;
        this.b = p63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p63 p63Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = p63Var.f;
                if (g73Var != null) {
                    g73Var.b(new s53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = p63Var.f;
                if (g73Var2 != null) {
                    g73Var2.b(new s53("No provider data returned.", (byte) 2));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
        }
    }
}
