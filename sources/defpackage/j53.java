package defpackage;
public final class j53 implements Runnable {
    public final byte a;
    public final l53 b;

    public j53(l53 l53Var, byte b) {
        this.a = b;
        this.b = l53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = l53Var.f;
                if (w43Var != null) {
                    w43Var.b(new k33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = l53Var.f;
                if (w43Var2 != null) {
                    w43Var2.b(new h43(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
        }
    }
}
