package defpackage;
public final class gh1 implements Runnable {
    public final byte a;
    public final ih1 b;

    public gh1(ih1 ih1Var, byte b) {
        this.a = b;
        this.b = ih1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ih1 ih1Var = this.b;
        switch (b) {
            case 0:
                hh1 hh1Var = ih1Var.a;
                if (hh1Var != null) {
                    hh1Var.d.requestFocus();
                    an.J3(ih1Var.a.d);
                    return;
                }
                return;
            default:
                ih1Var.h0();
                return;
        }
    }
}
