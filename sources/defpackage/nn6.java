package defpackage;
public final class nn6 implements Runnable {
    public final byte a;
    public final pn6 b;

    public nn6(pn6 pn6Var, byte b) {
        this.a = b;
        this.b = pn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        pn6 pn6Var = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = pn6Var.e;
                lc9Var.getAnimatedDrawable().J(0, false, false);
                lc9Var.d();
                tm6 tm6Var = pn6Var.a;
                if (tm6Var != null) {
                    tm6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                pn6Var.x = false;
                while (true) {
                    im2[] im2VarArr = pn6Var.a.f;
                    if (i < im2VarArr.length) {
                        im2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                pn6Var.postDelayed(new nn6(pn6Var, (byte) 3), 150L);
                nn6 nn6Var = pn6Var.y;
                pn6Var.removeCallbacks(nn6Var);
                pn6Var.postDelayed(nn6Var, 3000L);
                pn6Var.x = true;
                return;
            default:
                tm6 tm6Var2 = pn6Var.a;
                tm6Var2.e = false;
                tm6Var2.f[0].requestFocus();
                while (true) {
                    im2[] im2VarArr2 = tm6Var2.f;
                    if (i < im2VarArr2.length) {
                        im2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
