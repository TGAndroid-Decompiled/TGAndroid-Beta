package defpackage;
public final class kh1 implements Runnable {
    public final byte a;
    public final lh1 b;

    public kh1(lh1 lh1Var, byte b) {
        this.a = b;
        this.b = lh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh1 lh1Var = this.b;
        switch (b) {
            case 0:
                c71 c71Var = lh1Var.a;
                if (c71Var != null) {
                    c71Var.d.requestFocus();
                    cn.I3(lh1Var.a.d);
                    return;
                }
                return;
            default:
                lh1Var.g0();
                return;
        }
    }
}
