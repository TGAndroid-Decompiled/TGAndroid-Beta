package defpackage;
public final class qb5 implements Runnable {
    public final byte a;
    public final p54 b;
    public final int c;

    public qb5(p54 p54Var, int i, byte b) {
        this.a = b;
        this.b = p54Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                e97 e97Var = ((sb5) ((z63) p54Var.f).d).d;
                if (e97Var != null) {
                    e97Var.j(i);
                    return;
                }
                return;
            default:
                e97 e97Var2 = ((sb5) ((z63) p54Var.f).d).d;
                if (e97Var2 != null) {
                    e97Var2.k(i);
                    return;
                }
                return;
        }
    }
}
