package defpackage;
public final class ic implements Runnable {
    public final byte a;
    public final lc b;

    public ic(lc lcVar, byte b) {
        this.a = b;
        this.b = lcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lc lcVar = this.b;
        switch (b) {
            case 0:
                lcVar.V0();
                return;
            default:
                zv3 zv3Var = lcVar.f2;
                zv3Var.d.requestFocus();
                pm.J3(zv3Var.d);
                return;
        }
    }
}
