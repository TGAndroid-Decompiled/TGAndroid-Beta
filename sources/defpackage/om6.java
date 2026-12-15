package defpackage;
public final class om6 implements Runnable {
    public final byte a;
    public final rm6 b;

    public om6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                hb9 hb9Var = rm6Var.e;
                hb9Var.getAnimatedDrawable().J(0, false, false);
                hb9Var.d();
                wl6 wl6Var = rm6Var.a;
                if (wl6Var != null) {
                    wl6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                rm6Var.x = false;
                while (true) {
                    zm2[] zm2VarArr = rm6Var.a.f;
                    if (i < zm2VarArr.length) {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                rm6Var.postDelayed(new om6(rm6Var, (byte) 3), 150L);
                om6 om6Var = rm6Var.y;
                rm6Var.removeCallbacks(om6Var);
                rm6Var.postDelayed(om6Var, 3000L);
                rm6Var.x = true;
                return;
            default:
                wl6 wl6Var2 = rm6Var.a;
                wl6Var2.e = false;
                wl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr2 = wl6Var2.f;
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
