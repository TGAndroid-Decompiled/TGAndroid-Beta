package defpackage;
public final class ds6 implements Runnable {
    public final byte a;
    public final es6 b;

    public ds6(es6 es6Var, byte b) {
        this.a = b;
        this.b = es6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es6 es6Var = this.b;
        switch (b) {
            case 0:
                fs6 fs6Var = es6Var.d;
                if (es6Var.b) {
                    boolean z = fs6Var.P;
                    bi9 bi9Var = fs6Var.O;
                    ik1 ik1Var = fs6Var.n;
                    if (z && System.currentTimeMillis() - es6Var.a >= 10000) {
                        ik1Var.setAnimation(bi9Var);
                        bi9Var.J(0, false, false);
                        bi9Var.v0 = new ds6(es6Var, (byte) 1);
                        ik1Var.d();
                        es6Var.a = System.currentTimeMillis();
                    }
                    ik1Var.postDelayed(es6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                cm.f3(new ds6(es6Var, (byte) 2));
                return;
            default:
                fs6 fs6Var2 = es6Var.d;
                bi9 bi9Var2 = fs6Var2.N;
                bi9Var2.J(0, false, false);
                fs6Var2.n.setAnimation(bi9Var2);
                return;
        }
    }
}
