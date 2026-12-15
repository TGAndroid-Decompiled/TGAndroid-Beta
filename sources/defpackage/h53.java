package defpackage;
public final class h53 implements Runnable {
    public final byte a;
    public final i53 b;
    public final mz4 c;

    public h53(i53 i53Var, mz4 mz4Var, byte b) {
        this.a = b;
        this.b = i53Var;
        this.c = mz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mz4 mz4Var = this.c;
        i53 i53Var = this.b;
        switch (b) {
            case 0:
                i53Var.e().M(mz4Var);
                return;
            case 1:
                i53Var.e().M(mz4Var);
                return;
            default:
                i53Var.e().M(mz4Var);
                return;
        }
    }
}
