package defpackage;
public final class uj6 implements Runnable {
    public final byte a;
    public final wj6 b;

    public uj6(wj6 wj6Var, byte b) {
        this.a = b;
        this.b = wj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        wj6 wj6Var = this.b;
        switch (b) {
            case 0:
                n79 n79Var = wj6Var.e;
                n79Var.getAnimatedDrawable().J(0, false, false);
                n79Var.d();
                cj6 cj6Var = wj6Var.a;
                if (cj6Var != null) {
                    cj6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                wj6Var.x = false;
                while (true) {
                    em2[] em2VarArr = wj6Var.a.f;
                    if (i < em2VarArr.length) {
                        em2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                wj6Var.postDelayed(new uj6(wj6Var, (byte) 3), 150L);
                uj6 uj6Var = wj6Var.y;
                wj6Var.removeCallbacks(uj6Var);
                wj6Var.postDelayed(uj6Var, 3000L);
                wj6Var.x = true;
                return;
            default:
                cj6 cj6Var2 = wj6Var.a;
                cj6Var2.e = false;
                cj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr2 = cj6Var2.f;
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
