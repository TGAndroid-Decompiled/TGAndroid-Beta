package defpackage;
public final class p43 implements Runnable {
    public final byte a;
    public final r43 b;

    public p43(r43 r43Var, byte b) {
        this.a = b;
        this.b = r43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r43 r43Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = r43Var.f;
                if (c43Var != null) {
                    c43Var.r(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = r43Var.f;
                if (c43Var2 != null) {
                    c43Var2.r(new n33(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
        }
    }
}
