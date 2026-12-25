package defpackage;
public final class st9 implements Runnable {
    public final byte a;
    public final xt9 b;

    public st9(xt9 xt9Var, byte b) {
        this.a = b;
        this.b = xt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xt9 xt9Var = this.b;
        switch (b) {
            case 0:
                ot9 ot9Var = xt9Var.d;
                if (!ot9Var.l.isEmpty()) {
                    ot9Var.l.clear();
                    ot9Var.r();
                    return;
                }
                return;
            case 1:
                ot9 ot9Var2 = xt9Var.d;
                if (!ot9Var2.m.isEmpty()) {
                    ot9Var2.m.clear();
                    ot9Var2.r();
                    return;
                }
                return;
            case 2:
                ot9 ot9Var3 = xt9Var.d;
                if (!ot9Var3.n.isEmpty()) {
                    ot9Var3.n.clear();
                    ot9Var3.r();
                    return;
                }
                return;
            case 3:
                xt9Var.d.w(nt9.b);
                return;
            case 4:
                xt9Var.d.w(nt9.d);
                return;
            case 5:
                xt9Var.d.w(nt9.e);
                return;
            default:
                pe5 pe5Var = xt9Var.e;
                if (pe5Var != null && !pe5Var.g && !pe5Var.i) {
                    pe5Var.f();
                }
                tt9 tt9Var = xt9Var.h;
                if (tt9Var != null) {
                    tt9Var.run();
                    return;
                }
                return;
        }
    }
}
