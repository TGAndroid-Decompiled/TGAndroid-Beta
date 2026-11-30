package defpackage;
public final class u13 implements Runnable {
    public final byte a;
    public final a23 b;

    public u13(a23 a23Var, byte b) {
        this.a = b;
        this.b = a23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a23 a23Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = a23Var.f;
                if (q23Var != null) {
                    q23Var.B(new e13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var2 = a23Var.f;
                if (q23Var2 != null) {
                    q23Var2.B(new e13("No provider data returned.", (byte) 2));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
        }
    }
}
