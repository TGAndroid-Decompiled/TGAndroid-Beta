package defpackage;
public final class uc8 implements Runnable {
    public final byte a;
    public final xub b;

    public uc8(xub xubVar, byte b) {
        this.a = b;
        this.b = xubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xub xubVar = this.b;
        switch (b) {
            case 0:
                nd8 nd8Var = xubVar.U1;
                if (nd8Var != null) {
                    nd8Var.E0();
                    return;
                }
                return;
            default:
                xubVar.k2.t1.setVisibility(8);
                return;
        }
    }
}
