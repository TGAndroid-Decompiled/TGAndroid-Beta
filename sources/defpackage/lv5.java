package defpackage;
public final class lv5 implements Runnable {
    public final byte a;
    public final ov5 b;

    public lv5(ov5 ov5Var, byte b) {
        this.a = b;
        this.b = ov5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ov5 ov5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = ov5Var.A;
                if (e21Var != null) {
                    ov5Var.a.g(e21Var);
                    ov5Var.A = null;
                    return;
                }
                return;
            default:
                ov5Var.a(null, true, null);
                return;
        }
    }
}
