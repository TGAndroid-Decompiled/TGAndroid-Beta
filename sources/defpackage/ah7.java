package defpackage;
public final class ah7 implements Runnable {
    public final byte a;
    public final ov2 b;
    public final int c;

    public ah7(ov2 ov2Var, int i, byte b) {
        this.a = b;
        this.b = ov2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ov2 ov2Var = this.b;
        switch (b) {
            case 0:
                ov2Var.accept(Integer.valueOf(i));
                return;
            default:
                ov2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
