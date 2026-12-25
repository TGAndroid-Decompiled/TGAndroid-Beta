package defpackage;
public final class kt8 implements Runnable {
    public final byte a;
    public final ot8 b;

    public kt8(ot8 ot8Var, byte b) {
        this.a = b;
        this.b = ot8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot8 ot8Var = this.b;
        switch (b) {
            case 0:
                ot8Var.d();
                return;
            default:
                ot8Var.f();
                return;
        }
    }
}
