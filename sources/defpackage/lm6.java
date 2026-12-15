package defpackage;
public final class lm6 implements Runnable {
    public final byte a;
    public final om6 b;

    public lm6(om6 om6Var, byte b) {
        this.a = b;
        this.b = om6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        om6 om6Var = this.b;
        switch (b) {
            case 0:
                db9 db9Var = om6Var.e;
                db9Var.getAnimatedDrawable().J(0, false, false);
                db9Var.d();
                tl6 tl6Var = om6Var.a;
                if (tl6Var != null) {
                    tl6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                om6Var.x = false;
                while (true) {
                    zm2[] zm2VarArr = om6Var.a.f;
                    if (i < zm2VarArr.length) {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                om6Var.postDelayed(new lm6(om6Var, (byte) 3), 150L);
                lm6 lm6Var = om6Var.y;
                om6Var.removeCallbacks(lm6Var);
                om6Var.postDelayed(lm6Var, 3000L);
                om6Var.x = true;
                return;
            default:
                tl6 tl6Var2 = om6Var.a;
                tl6Var2.e = false;
                tl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr2 = tl6Var2.f;
                    if (i < zm2VarArr2.length) {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
