package defpackage;
public final class c43 implements Runnable {
    public final byte a;
    public final g43 b;
    public final l33 c;

    public c43(g43 g43Var, l33 l33Var, byte b) {
        this.a = b;
        this.b = g43Var;
        this.c = l33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        g43 g43Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = g43Var.f;
                if (w43Var != null) {
                    w43Var.b(obj);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = g43Var.f;
                if (w43Var2 != null) {
                    if (obj == null) {
                        obj = new k33("No provider data returned", (byte) 2);
                    }
                    w43Var2.b(obj);
                    return;
                }
                ry5.e("callback");
                throw null;
        }
    }
}
