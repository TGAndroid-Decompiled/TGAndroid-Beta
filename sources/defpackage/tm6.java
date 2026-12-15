package defpackage;
public final class tm6 implements Runnable {
    public final byte a;
    public final um6 b;

    public tm6(um6 um6Var, byte b) {
        this.a = b;
        this.b = um6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        um6 um6Var = this.b;
        switch (b) {
            case 0:
                vm6 vm6Var = um6Var.d;
                if (um6Var.b) {
                    boolean z = vm6Var.M;
                    ab9 ab9Var = vm6Var.L;
                    oj1 oj1Var = vm6Var.n;
                    if (z && System.currentTimeMillis() - um6Var.a >= 10000) {
                        oj1Var.setAnimation(ab9Var);
                        ab9Var.J(0, false, false);
                        ab9Var.u0 = new tm6(um6Var, (byte) 1);
                        oj1Var.d();
                        um6Var.a = System.currentTimeMillis();
                    }
                    oj1Var.postDelayed(um6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                bm.f3(new tm6(um6Var, (byte) 2));
                return;
            default:
                vm6 vm6Var2 = um6Var.d;
                ab9 ab9Var2 = vm6Var2.K;
                ab9Var2.J(0, false, false);
                vm6Var2.n.setAnimation(ab9Var2);
                return;
        }
    }
}
