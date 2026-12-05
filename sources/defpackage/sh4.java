package defpackage;
public final class sh4 implements Runnable {
    public final byte a;
    public final ri4 b;

    public sh4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                ri4Var.p0();
                return;
            default:
                ri4Var.o0();
                return;
        }
    }
}
