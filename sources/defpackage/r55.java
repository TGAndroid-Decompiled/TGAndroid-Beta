package defpackage;
public final class r55 implements Runnable {
    public final byte a;
    public final m14 b;
    public final int c;

    public r55(m14 m14Var, int i, byte b) {
        this.a = b;
        this.b = m14Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        m14 m14Var = this.b;
        switch (b) {
            case 0:
                j27 j27Var = ((t55) ((jp3) m14Var.f).d).d;
                if (j27Var != null) {
                    j27Var.j(i);
                    return;
                }
                return;
            default:
                j27 j27Var2 = ((t55) ((jp3) m14Var.f).d).d;
                if (j27Var2 != null) {
                    j27Var2.k(i);
                    return;
                }
                return;
        }
    }
}
