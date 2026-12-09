package defpackage;
public final class v33 implements Runnable {
    public final byte a;
    public final z33 b;
    public final d33 c;

    public v33(z33 z33Var, d33 d33Var, byte b) {
        this.a = b;
        this.b = z33Var;
        this.c = d33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        z33 z33Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = z33Var.f;
                if (p43Var != null) {
                    p43Var.F(obj);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = z33Var.f;
                if (p43Var2 != null) {
                    if (obj == null) {
                        obj = new c33("No provider data returned", (byte) 2);
                    }
                    p43Var2.F(obj);
                    return;
                }
                hx5.e("callback");
                throw null;
        }
    }
}
