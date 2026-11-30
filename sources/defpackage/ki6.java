package defpackage;
public final class ki6 implements Runnable {
    public final byte a;
    public final li6 b;

    public ki6(li6 li6Var, byte b) {
        this.a = b;
        this.b = li6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        li6 li6Var = this.b;
        switch (b) {
            case 0:
                mi6 mi6Var = li6Var.d;
                if (li6Var.b) {
                    boolean z = mi6Var.M;
                    p59 p59Var = mi6Var.L;
                    fi1 fi1Var = mi6Var.n;
                    if (z && System.currentTimeMillis() - li6Var.a >= 10000) {
                        fi1Var.setAnimation(p59Var);
                        p59Var.I(0, false, false);
                        p59Var.u0 = new ki6(li6Var, (byte) 1);
                        fi1Var.d();
                        li6Var.a = System.currentTimeMillis();
                    }
                    fi1Var.postDelayed(li6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                hl.d3(new ki6(li6Var, (byte) 2));
                return;
            default:
                mi6 mi6Var2 = li6Var.d;
                p59 p59Var2 = mi6Var2.K;
                p59Var2.I(0, false, false);
                mi6Var2.n.setAnimation(p59Var2);
                return;
        }
    }
}
