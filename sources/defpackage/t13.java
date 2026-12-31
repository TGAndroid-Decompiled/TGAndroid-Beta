package defpackage;
public final class t13 implements Runnable {
    public final byte a;
    public final z13 b;

    public t13(z13 z13Var, byte b) {
        this.a = b;
        this.b = z13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z13 z13Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = z13Var.f;
                if (p23Var != null) {
                    p23Var.f(new d13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var2 = z13Var.f;
                if (p23Var2 != null) {
                    p23Var2.f(new d13("No provider data returned.", (byte) 2));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
        }
    }
}
