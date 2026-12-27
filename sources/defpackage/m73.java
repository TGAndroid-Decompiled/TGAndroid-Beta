package defpackage;
public final class m73 implements Runnable {
    public final byte a;
    public final o73 b;

    public m73(o73 o73Var, byte b) {
        this.a = b;
        this.b = o73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o73 o73Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = o73Var.f;
                if (a73Var != null) {
                    a73Var.v(new m53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = o73Var.f;
                if (a73Var2 != null) {
                    a73Var2.v(new k63(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
        }
    }
}
