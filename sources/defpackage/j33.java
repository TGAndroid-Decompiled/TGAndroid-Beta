package defpackage;
public final class j33 implements Runnable {
    public final byte a;
    public final p33 b;

    public j33(p33 p33Var, byte b) {
        this.a = b;
        this.b = p33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p33 p33Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = p33Var.f;
                if (f43Var != null) {
                    f43Var.a(new s23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = p33Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(new s23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
        }
    }
}
