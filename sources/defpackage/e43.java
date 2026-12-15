package defpackage;
public final class e43 implements Runnable {
    public final byte a;
    public final k43 b;

    public e43(k43 k43Var, byte b) {
        this.a = b;
        this.b = k43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k43 k43Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = k43Var.f;
                if (a53Var != null) {
                    a53Var.M(new n33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = k43Var.f;
                if (a53Var2 != null) {
                    a53Var2.M(new n33("No provider data returned.", (byte) 2));
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
        }
    }
}
