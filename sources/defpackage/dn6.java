package defpackage;
public final class dn6 implements Runnable {
    public final byte a;
    public final gn6 b;

    public dn6(gn6 gn6Var, byte b) {
        this.a = b;
        this.b = gn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        gn6 gn6Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = gn6Var.e;
                fd9Var.getAnimatedDrawable().J(0, false, false);
                fd9Var.d();
                lm6 lm6Var = gn6Var.a;
                if (lm6Var != null) {
                    lm6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                gn6Var.x = false;
                while (true) {
                    ym2[] ym2VarArr = gn6Var.a.f;
                    if (i < ym2VarArr.length) {
                        ym2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                gn6Var.postDelayed(new dn6(gn6Var, (byte) 3), 150L);
                dn6 dn6Var = gn6Var.y;
                gn6Var.removeCallbacks(dn6Var);
                gn6Var.postDelayed(dn6Var, 3000L);
                gn6Var.x = true;
                return;
            default:
                lm6 lm6Var2 = gn6Var.a;
                lm6Var2.e = false;
                lm6Var2.f[0].requestFocus();
                while (true) {
                    ym2[] ym2VarArr2 = lm6Var2.f;
                    if (i < ym2VarArr2.length) {
                        ym2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
