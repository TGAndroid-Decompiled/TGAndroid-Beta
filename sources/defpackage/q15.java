package defpackage;
public final class q15 implements Runnable {
    public final byte a;
    public final az3 b;
    public final int c;

    public q15(az3 az3Var, int i, byte b) {
        this.a = b;
        this.b = az3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        az3 az3Var = this.b;
        switch (b) {
            case 0:
                oy6 oy6Var = ((s15) ((cn3) az3Var.f).d).d;
                if (oy6Var != null) {
                    oy6Var.j(i);
                    return;
                }
                return;
            default:
                oy6 oy6Var2 = ((s15) ((cn3) az3Var.f).d).d;
                if (oy6Var2 != null) {
                    oy6Var2.k(i);
                    return;
                }
                return;
        }
    }
}
