package defpackage;
public final class c33 implements Runnable {
    public final byte a;
    public final e33 b;

    public c33(e33 e33Var, byte b) {
        this.a = b;
        this.b = e33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e33 e33Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = e33Var.f;
                if (q23Var != null) {
                    q23Var.B(new e13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var2 = e33Var.f;
                if (q23Var2 != null) {
                    q23Var2.B(new b23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
        }
    }
}
