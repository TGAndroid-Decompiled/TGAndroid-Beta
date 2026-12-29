package defpackage;
public final class hc implements Runnable {
    public final byte a;
    public final kc b;

    public hc(kc kcVar, byte b) {
        this.a = b;
        this.b = kcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc kcVar = this.b;
        switch (b) {
            case 0:
                kcVar.V0();
                return;
            default:
                qx3 qx3Var = kcVar.f2;
                qx3Var.d.requestFocus();
                nm.J3(qx3Var.d);
                return;
        }
    }
}
