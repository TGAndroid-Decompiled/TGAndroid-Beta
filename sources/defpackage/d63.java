package defpackage;
public final class d63 implements Runnable {
    public final byte a;
    public final j63 b;

    public d63(j63 j63Var, byte b) {
        this.a = b;
        this.b = j63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j63 j63Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = j63Var.f;
                if (a73Var != null) {
                    a73Var.v(new m53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = j63Var.f;
                if (a73Var2 != null) {
                    a73Var2.v(new m53("No provider data returned.", (byte) 2));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
        }
    }
}
