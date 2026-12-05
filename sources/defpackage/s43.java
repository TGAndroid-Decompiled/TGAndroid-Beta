package defpackage;
public final class s43 implements Runnable {
    public final byte a;
    public final u43 b;

    public s43(u43 u43Var, byte b) {
        this.a = b;
        this.b = u43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u43 u43Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = u43Var.f;
                if (f43Var != null) {
                    f43Var.a(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(new p33(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
        }
    }
}
