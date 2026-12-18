package defpackage;
public final class qm7 implements Runnable {
    public final byte a;
    public final lx2 b;
    public final int c;

    public qm7(lx2 lx2Var, int i, byte b) {
        this.a = b;
        this.b = lx2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lx2 lx2Var = this.b;
        switch (b) {
            case 0:
                lx2Var.accept(Integer.valueOf(i));
                return;
            default:
                lx2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
