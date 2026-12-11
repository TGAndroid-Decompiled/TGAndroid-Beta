package defpackage;
public final class sp8 implements Runnable {
    public final byte a;
    public final aq8 b;

    public sp8(aq8 aq8Var, boolean z) {
        this.a = (byte) 0;
        this.b = aq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aq8 aq8Var = this.b;
        switch (b) {
            case 0:
                am.f3(new sp8(aq8Var, (byte) 3));
                td2 td2Var = aq8Var.M;
                if (td2Var != null) {
                    td2Var.setVisibility(0);
                    td2 td2Var2 = aq8Var.M;
                    td2Var2.f6 = null;
                    td2Var2.invalidate();
                }
                av1 av1Var = aq8Var.f0;
                if (av1Var != null) {
                    am.f3(av1Var);
                    aq8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                aq8Var.b(false);
                return;
            case 2:
                aq8Var.b(false);
                return;
            default:
                aq8Var.c();
                return;
        }
    }

    public sp8(aq8 aq8Var, byte b) {
        this.a = b;
        this.b = aq8Var;
    }
}
