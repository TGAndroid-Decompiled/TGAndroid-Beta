package defpackage;
public final class b53 implements Runnable {
    public final byte a;
    public final d53 b;

    public b53(d53 d53Var, byte b) {
        this.a = b;
        this.b = d53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d53 d53Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = d53Var.f;
                if (p43Var != null) {
                    p43Var.F(new c33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = d53Var.f;
                if (p43Var2 != null) {
                    p43Var2.F(new a43(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
        }
    }
}
