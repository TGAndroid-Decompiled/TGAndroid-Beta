package defpackage;
public final class aj6 implements Runnable {
    public final byte a;
    public final cj6 b;

    public aj6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                r69 r69Var = cj6Var.e;
                r69Var.getAnimatedDrawable().I(0, false, false);
                r69Var.d();
                ii6 ii6Var = cj6Var.a;
                if (ii6Var != null) {
                    ii6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                cj6Var.x = false;
                while (true) {
                    rl2[] rl2VarArr = cj6Var.a.f;
                    if (i < rl2VarArr.length) {
                        rl2VarArr[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                cj6Var.postDelayed(new aj6(cj6Var, (byte) 3), 150L);
                aj6 aj6Var = cj6Var.y;
                cj6Var.removeCallbacks(aj6Var);
                cj6Var.postDelayed(aj6Var, 3000L);
                cj6Var.x = true;
                return;
            default:
                ii6 ii6Var2 = cj6Var.a;
                ii6Var2.e = false;
                ii6Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr2 = ii6Var2.f;
                    if (i < rl2VarArr2.length) {
                        rl2VarArr2[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
