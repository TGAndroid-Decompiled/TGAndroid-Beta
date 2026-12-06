package defpackage;
public final class gf7 implements Runnable {
    public final byte a;
    public final pv2 b;
    public final int c;

    public gf7(pv2 pv2Var, int i, byte b) {
        this.a = b;
        this.b = pv2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pv2 pv2Var = this.b;
        switch (b) {
            case 0:
                pv2Var.accept(Integer.valueOf(i));
                return;
            default:
                pv2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
