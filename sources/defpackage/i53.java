package defpackage;
public final class i53 implements Runnable {
    public final byte a;
    public final o53 b;

    public i53(o53 o53Var, byte b) {
        this.a = b;
        this.b = o53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o53 o53Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = o53Var.f;
                if (e63Var != null) {
                    e63Var.b(new s43("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = o53Var.f;
                if (e63Var2 != null) {
                    e63Var2.b(new s43("No provider data returned.", (byte) 2));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
        }
    }
}
