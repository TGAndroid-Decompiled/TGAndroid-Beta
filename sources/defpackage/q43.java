package defpackage;
public final class q43 implements Runnable {
    public final byte a;
    public final s43 b;

    public q43(s43 s43Var, byte b) {
        this.a = b;
        this.b = s43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s43 s43Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = s43Var.f;
                if (d43Var != null) {
                    d43Var.r(new s23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = s43Var.f;
                if (d43Var2 != null) {
                    d43Var2.r(new o33(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
        }
    }
}
