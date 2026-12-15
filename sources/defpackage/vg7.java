package defpackage;
public final class vg7 implements Runnable {
    public final byte a;
    public final fw2 b;
    public final int c;

    public vg7(fw2 fw2Var, int i, byte b) {
        this.a = b;
        this.b = fw2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                fw2Var.accept(Integer.valueOf(i));
                return;
            default:
                fw2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
