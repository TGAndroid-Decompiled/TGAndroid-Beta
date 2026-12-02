package defpackage;
public final class i35 implements Runnable {
    public final byte a;
    public final r04 b;
    public final int c;

    public i35(r04 r04Var, int i, byte b) {
        this.a = b;
        this.b = r04Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                g07 g07Var = ((k35) ((no3) r04Var.f).d).d;
                if (g07Var != null) {
                    g07Var.j(i);
                    return;
                }
                return;
            default:
                g07 g07Var2 = ((k35) ((no3) r04Var.f).d).d;
                if (g07Var2 != null) {
                    g07Var2.k(i);
                    return;
                }
                return;
        }
    }
}
