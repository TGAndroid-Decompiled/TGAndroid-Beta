package defpackage;
public final class p33 implements Runnable {
    public final byte a;
    public final t33 b;
    public final x23 c;

    public p33(t33 t33Var, x23 x23Var, byte b) {
        this.a = b;
        this.b = t33Var;
        this.c = x23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        t33 t33Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = t33Var.f;
                if (j43Var != null) {
                    j43Var.F(obj);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = t33Var.f;
                if (j43Var2 != null) {
                    if (obj == null) {
                        obj = new w23("No provider data returned", (byte) 2);
                    }
                    j43Var2.F(obj);
                    return;
                }
                dw5.e("callback");
                throw null;
        }
    }
}
