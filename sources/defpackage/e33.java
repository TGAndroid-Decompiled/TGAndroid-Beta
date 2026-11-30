package defpackage;
public final class e33 implements Runnable {
    public final byte a;
    public final g33 b;

    public e33(g33 g33Var, byte b) {
        this.a = b;
        this.b = g33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(new f13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(new c23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
