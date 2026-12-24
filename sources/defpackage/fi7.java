package defpackage;
public final class fi7 implements Runnable {
    public final byte a;
    public final dw2 b;
    public final int c;

    public fi7(dw2 dw2Var, int i, byte b) {
        this.a = b;
        this.b = dw2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                dw2Var.accept(Integer.valueOf(i));
                return;
            default:
                dw2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
