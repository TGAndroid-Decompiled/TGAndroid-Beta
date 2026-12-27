package defpackage;
public final class jj4 implements Runnable {
    public final byte a;
    public final rj4 b;
    public final int c;

    public jj4(rj4 rj4Var, int i, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                fk4 fk4Var = rj4Var.h0;
                if (fk4Var != null) {
                    fk4Var.b(rj4Var, i);
                }
                rj4Var.g();
                return;
            case 1:
                rj4Var.G0.add(Integer.valueOf(i));
                return;
            case 2:
                rj4Var.G0.remove(Integer.valueOf(i));
                return;
            default:
                rj4Var.G0.remove(Integer.valueOf(i));
                return;
        }
    }
}
