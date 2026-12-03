package defpackage;
public final class j35 implements Runnable {
    public final byte a;
    public final s04 b;
    public final int c;

    public j35(s04 s04Var, int i, byte b) {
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
                g07 g07Var = ((l35) ((oo3) s04Var.f).d).d;
                if (g07Var != null) {
                    g07Var.j(i);
                    return;
                }
                return;
            default:
                g07 g07Var2 = ((l35) ((oo3) s04Var.f).d).d;
                if (g07Var2 != null) {
                    g07Var2.k(i);
                    return;
                }
                return;
        }
    }
}
