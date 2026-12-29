package defpackage;
public final class aq1 implements Runnable {
    public final byte a;
    public final p00 b;

    public aq1(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(p00Var);
                return;
            default:
                br8 br8Var = (br8) p00Var.j2;
                pd2 pd2Var = br8Var.n;
                if (pd2Var != null && pd2Var.getDelegate() != null) {
                    br8Var.n.getDelegate().s1(br8Var.n, false);
                    return;
                }
                return;
        }
    }
}
