package defpackage;
public final class l63 implements Runnable {
    public final byte a;
    public final r63 b;

    public l63(r63 r63Var, byte b) {
        this.a = b;
        this.b = r63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r63 r63Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = r63Var.f;
                if (i73Var != null) {
                    i73Var.b(new u53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = r63Var.f;
                if (i73Var2 != null) {
                    i73Var2.b(new u53("No provider data returned.", (byte) 2));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
        }
    }
}
