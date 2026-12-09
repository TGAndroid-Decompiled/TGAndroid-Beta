package defpackage;
public final class ql6 implements Runnable {
    public final byte a;
    public final tl6 b;

    public ql6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                la9 la9Var = tl6Var.e;
                la9Var.getAnimatedDrawable().J(0, false, false);
                la9Var.d();
                yk6 yk6Var = tl6Var.a;
                if (yk6Var != null) {
                    yk6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                tl6Var.x = false;
                while (true) {
                    nm2[] nm2VarArr = tl6Var.a.f;
                    if (i < nm2VarArr.length) {
                        nm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                tl6Var.postDelayed(new ql6(tl6Var, (byte) 3), 150L);
                ql6 ql6Var = tl6Var.y;
                tl6Var.removeCallbacks(ql6Var);
                tl6Var.postDelayed(ql6Var, 3000L);
                tl6Var.x = true;
                return;
            default:
                yk6 yk6Var2 = tl6Var.a;
                yk6Var2.e = false;
                yk6Var2.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr2 = yk6Var2.f;
                    if (i < nm2VarArr2.length) {
                        nm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
