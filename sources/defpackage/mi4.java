package defpackage;
public final class mi4 implements Runnable {
    public final byte a;
    public final kj4 b;

    public mi4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.q0();
                return;
            default:
                kj4Var.p0();
                return;
        }
    }
}
