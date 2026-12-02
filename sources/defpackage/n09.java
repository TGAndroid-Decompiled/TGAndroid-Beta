package defpackage;
public final class n09 implements Runnable {
    public final byte a;
    public final q09 b;
    public final int c;

    public n09(q09 q09Var, int i, byte b) {
        this.a = b;
        this.b = q09Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        q09 q09Var = this.b;
        switch (b) {
            case 0:
                q09Var.b.e(i, q09Var.d.i(i));
                return;
            default:
                q09Var.b.e(i, q09Var.d.i(i));
                return;
        }
    }
}
