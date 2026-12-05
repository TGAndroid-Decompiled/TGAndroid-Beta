package defpackage;
public final class r35 implements Runnable {
    public final byte a;
    public final s04 b;
    public final int c;

    public r35(s04 s04Var, int i, byte b) {
        this.a = b;
        this.b = s04Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s04 s04Var = this.b;
        switch (b) {
            case 0:
                r07 r07Var = ((t35) ((oo3) s04Var.f).d).d;
                if (r07Var != null) {
                    r07Var.j(i);
                    return;
                }
                return;
            default:
                r07 r07Var2 = ((t35) ((oo3) s04Var.f).d).d;
                if (r07Var2 != null) {
                    r07Var2.k(i);
                    return;
                }
                return;
        }
    }
}
