package defpackage;
public final class ae8 implements Runnable {
    public final byte a;
    public final ce8 b;
    public final rz c;

    public ae8(ce8 ce8Var, rz rzVar, byte b) {
        this.a = b;
        this.b = ce8Var;
        this.c = rzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz rzVar = this.c;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.p(rzVar, true);
                return;
            default:
                ce8Var.f.f(new ae8(ce8Var, rzVar, (byte) 0));
                return;
        }
    }
}
