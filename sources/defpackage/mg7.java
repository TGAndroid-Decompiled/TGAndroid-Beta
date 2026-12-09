package defpackage;
public final class mg7 implements Runnable {
    public final byte a;
    public final vv2 b;
    public final int c;

    public mg7(vv2 vv2Var, int i, byte b) {
        this.a = b;
        this.b = vv2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vv2 vv2Var = this.b;
        switch (b) {
            case 0:
                vv2Var.accept(Integer.valueOf(i));
                return;
            default:
                vv2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
