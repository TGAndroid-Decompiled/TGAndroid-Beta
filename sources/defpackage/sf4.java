package defpackage;
public final class sf4 implements Runnable {
    public final byte a;
    public final ag4 b;
    public final int c;

    public sf4(ag4 ag4Var, int i, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                ng4 ng4Var = ag4Var.f0;
                if (ng4Var != null) {
                    ng4Var.b(ag4Var, i);
                }
                ag4Var.i();
                return;
            case 1:
                ag4Var.C0.add(Integer.valueOf(i));
                return;
            case 2:
                ag4Var.C0.remove(Integer.valueOf(i));
                return;
            default:
                ag4Var.C0.remove(Integer.valueOf(i));
                return;
        }
    }
}
