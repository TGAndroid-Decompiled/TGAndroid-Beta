package defpackage;
public final class n63 implements Runnable {
    public final byte a;
    public final r63 b;
    public final v53 c;

    public n63(r63 r63Var, v53 v53Var, byte b) {
        this.a = b;
        this.b = r63Var;
        this.c = v53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        r63 r63Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = r63Var.f;
                if (i73Var != null) {
                    i73Var.b(obj);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = r63Var.f;
                if (i73Var2 != null) {
                    if (obj == null) {
                        obj = new u53("No provider data returned", (byte) 2);
                    }
                    i73Var2.b(obj);
                    return;
                }
                q46.e("callback");
                throw null;
        }
    }
}
