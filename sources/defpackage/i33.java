package defpackage;
public final class i33 implements Runnable {
    public final byte a;
    public final o33 b;

    public i33(o33 o33Var, byte b) {
        this.a = b;
        this.b = o33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = o33Var.f;
                if (f43Var != null) {
                    f43Var.a(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = o33Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(new r23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
        }
    }
}
