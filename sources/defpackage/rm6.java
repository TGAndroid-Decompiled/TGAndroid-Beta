package defpackage;
public final class rm6 implements Runnable {
    public final byte a;
    public final tm6 b;

    public rm6(tm6 tm6Var, byte b) {
        this.a = b;
        this.b = tm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        tm6 tm6Var = this.b;
        switch (b) {
            case 0:
                sa9 sa9Var = tm6Var.e;
                sa9Var.getAnimatedDrawable().J(0, false, false);
                sa9Var.d();
                zl6 zl6Var = tm6Var.a;
                if (zl6Var != null) {
                    zl6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                tm6Var.x = false;
                while (true) {
                    hm2[] hm2VarArr = tm6Var.a.f;
                    if (i < hm2VarArr.length) {
                        hm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                tm6Var.postDelayed(new rm6(tm6Var, (byte) 3), 150L);
                rm6 rm6Var = tm6Var.y;
                tm6Var.removeCallbacks(rm6Var);
                tm6Var.postDelayed(rm6Var, 3000L);
                tm6Var.x = true;
                return;
            default:
                zl6 zl6Var2 = tm6Var.a;
                zl6Var2.e = false;
                zl6Var2.f[0].requestFocus();
                while (true) {
                    hm2[] hm2VarArr2 = zl6Var2.f;
                    if (i < hm2VarArr2.length) {
                        hm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
