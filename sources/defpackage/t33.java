package defpackage;
public final class t33 implements Runnable {
    public final byte a;
    public final x33 b;
    public final b33 c;

    public t33(x33 x33Var, b33 b33Var, byte b) {
        this.a = b;
        this.b = x33Var;
        this.c = b33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        x33 x33Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = x33Var.f;
                if (n43Var != null) {
                    n43Var.D(obj);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = x33Var.f;
                if (n43Var2 != null) {
                    if (obj == null) {
                        obj = new a33("No provider data returned", (byte) 2);
                    }
                    n43Var2.D(obj);
                    return;
                }
                fx5.e("callback");
                throw null;
        }
    }
}
