package defpackage;
public final class ls7 implements Runnable {
    public final byte a;
    public final nt7 b;
    public final int c;

    public ls7(nt7 nt7Var, int i, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        it7 it7Var;
        byte b = this.a;
        int i = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.X1(i);
                return;
            case 1:
                if (!nt7Var.h && (it7Var = nt7Var.b[i].g) != null) {
                    it7Var.post(new ls7(nt7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                nt7Var.C1(i);
                return;
            case 3:
                nt7Var.E1(i);
                nt7Var.C1(i);
                nt7Var.X1(i);
                return;
            default:
                nt7Var.E1(i);
                nt7Var.C1(i);
                nt7Var.f2();
                nt7Var.c2(i, false);
                return;
        }
    }
}
