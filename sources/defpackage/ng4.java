package defpackage;
public final class ng4 implements Runnable {
    public final byte a;
    public final mh4 b;

    public ng4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                mh4Var.o0();
                return;
            default:
                mh4Var.n0();
                return;
        }
    }
}
