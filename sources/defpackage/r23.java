package defpackage;
public final class r23 implements Runnable {
    public final byte a;
    public final x23 b;

    public r23(x23 x23Var, byte b) {
        this.a = b;
        this.b = x23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x23 x23Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = x23Var.f;
                if (o33Var != null) {
                    o33Var.a(new a23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = x23Var.f;
                if (o33Var2 != null) {
                    o33Var2.a(new a23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
        }
    }
}
