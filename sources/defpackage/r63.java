package defpackage;
public final class r63 implements Runnable {
    public final byte a;
    public final t63 b;

    public r63(t63 t63Var, byte b) {
        this.a = b;
        this.b = t63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = t63Var.f;
                if (e63Var != null) {
                    e63Var.b(new s43("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = t63Var.f;
                if (e63Var2 != null) {
                    e63Var2.b(new p53(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
        }
    }
}
