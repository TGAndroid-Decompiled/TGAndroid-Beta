package defpackage;
public final class t55 implements Runnable {
    public final byte a;
    public final o14 b;
    public final int c;

    public t55(o14 o14Var, int i, byte b) {
        this.a = b;
        this.b = o14Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o14 o14Var = this.b;
        switch (b) {
            case 0:
                m27 m27Var = ((v55) ((lp3) o14Var.f).d).d;
                if (m27Var != null) {
                    m27Var.j(i);
                    return;
                }
                return;
            default:
                m27 m27Var2 = ((v55) ((lp3) o14Var.f).d).d;
                if (m27Var2 != null) {
                    m27Var2.k(i);
                    return;
                }
                return;
        }
    }
}
