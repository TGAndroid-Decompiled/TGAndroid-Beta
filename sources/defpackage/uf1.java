package defpackage;
public final class uf1 implements Runnable {
    public final byte a;
    public final vf1 b;

    public uf1(vf1 vf1Var, byte b) {
        this.a = b;
        this.b = vf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf1 vf1Var = this.b;
        switch (b) {
            case 0:
                n51 n51Var = vf1Var.a;
                if (n51Var != null) {
                    n51Var.d.requestFocus();
                    bm.H3(vf1Var.a.d);
                    return;
                }
                return;
            default:
                vf1Var.a0();
                return;
        }
    }
}
