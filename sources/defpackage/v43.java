package defpackage;
public final class v43 implements Runnable {
    public final byte a;
    public final x43 b;

    public v43(x43 x43Var, byte b) {
        this.a = b;
        this.b = x43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x43 x43Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = x43Var.f;
                if (j43Var != null) {
                    j43Var.F(new w23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = x43Var.f;
                if (j43Var2 != null) {
                    j43Var2.F(new u33(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
        }
    }
}
