package defpackage;
public final class r33 implements Runnable {
    public final byte a;
    public final x33 b;

    public r33(x33 x33Var, byte b) {
        this.a = b;
        this.b = x33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x33 x33Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = x33Var.f;
                if (n43Var != null) {
                    n43Var.D(new a33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = x33Var.f;
                if (n43Var2 != null) {
                    n43Var2.D(new a33("No provider data returned.", (byte) 2));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
        }
    }
}
