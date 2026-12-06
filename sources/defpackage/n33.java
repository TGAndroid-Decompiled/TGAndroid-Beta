package defpackage;
public final class n33 implements Runnable {
    public final byte a;
    public final t33 b;

    public n33(t33 t33Var, byte b) {
        this.a = b;
        this.b = t33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t33 t33Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = t33Var.f;
                if (j43Var != null) {
                    j43Var.F(new w23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = t33Var.f;
                if (j43Var2 != null) {
                    j43Var2.F(new w23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
        }
    }
}
