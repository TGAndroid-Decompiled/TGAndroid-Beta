package defpackage;
public final class t23 implements Runnable {
    public final byte a;
    public final x23 b;
    public final b23 c;

    public t23(x23 x23Var, b23 b23Var, byte b) {
        this.a = b;
        this.b = x23Var;
        this.c = b23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        x23 x23Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = x23Var.f;
                if (o33Var != null) {
                    o33Var.a(obj);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = x23Var.f;
                if (o33Var2 != null) {
                    if (obj == null) {
                        obj = new a23("No provider data returned", (byte) 2);
                    }
                    o33Var2.a(obj);
                    return;
                }
                pt5.e("callback");
                throw null;
        }
    }
}
