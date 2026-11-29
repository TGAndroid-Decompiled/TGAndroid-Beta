package defpackage;
public final class gc implements Runnable {
    public final byte a;
    public final kc b;

    public gc(kc kcVar, byte b) {
        this.a = b;
        this.b = kcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc kcVar = this.b;
        switch (b) {
            case 0:
                kcVar.a1();
                return;
            default:
                iv3 iv3Var = kcVar.g2;
                iv3Var.d.requestFocus();
                hm.E3(iv3Var.d);
                return;
        }
    }
}
