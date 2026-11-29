package defpackage;
public final class a43 implements Runnable {
    public final byte a;
    public final c43 b;

    public a43(c43 c43Var, byte b) {
        this.a = b;
        this.b = c43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = c43Var.f;
                if (o33Var != null) {
                    o33Var.a(new a23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = c43Var.f;
                if (o33Var2 != null) {
                    o33Var2.a(new y23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
        }
    }
}
