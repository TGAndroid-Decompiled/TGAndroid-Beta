package defpackage;
public final class gk6 implements Runnable {
    public final byte a;
    public final ik6 b;

    public gk6(ik6 ik6Var, byte b) {
        this.a = b;
        this.b = ik6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ik6 ik6Var = this.b;
        switch (b) {
            case 0:
                x89 x89Var = ik6Var.e;
                x89Var.getAnimatedDrawable().J(0, false, false);
                x89Var.d();
                oj6 oj6Var = ik6Var.a;
                if (oj6Var != null) {
                    oj6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                ik6Var.x = false;
                while (true) {
                    em2[] em2VarArr = ik6Var.a.f;
                    if (i < em2VarArr.length) {
                        em2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                ik6Var.postDelayed(new gk6(ik6Var, (byte) 3), 150L);
                gk6 gk6Var = ik6Var.y;
                ik6Var.removeCallbacks(gk6Var);
                ik6Var.postDelayed(gk6Var, 3000L);
                ik6Var.x = true;
                return;
            default:
                oj6 oj6Var2 = ik6Var.a;
                oj6Var2.e = false;
                oj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr2 = oj6Var2.f;
                    if (i < em2VarArr2.length) {
                        em2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
