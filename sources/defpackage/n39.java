package defpackage;
public final class n39 implements Runnable {
    public final byte a;
    public final r39 b;
    public final int c;

    public n39(r39 r39Var, int i, byte b) {
        this.a = b;
        this.b = r39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r39 r39Var = this.b;
        switch (b) {
            case 0:
                r39Var.b.e(i, r39Var.d.i(i));
                return;
            default:
                r39Var.b.e(i, r39Var.d.i(i));
                return;
        }
    }
}
