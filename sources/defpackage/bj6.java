package defpackage;
public final class bj6 implements Runnable {
    public final byte a;
    public final dj6 b;

    public bj6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                u69 u69Var = dj6Var.e;
                u69Var.getAnimatedDrawable().I(0, false, false);
                u69Var.d();
                ji6 ji6Var = dj6Var.a;
                if (ji6Var != null) {
                    ji6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                dj6Var.x = false;
                while (true) {
                    rl2[] rl2VarArr = dj6Var.a.f;
                    if (i < rl2VarArr.length) {
                        rl2VarArr[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                dj6Var.postDelayed(new bj6(dj6Var, (byte) 3), 150L);
                bj6 bj6Var = dj6Var.y;
                dj6Var.removeCallbacks(bj6Var);
                dj6Var.postDelayed(bj6Var, 3000L);
                dj6Var.x = true;
                return;
            default:
                ji6 ji6Var2 = dj6Var.a;
                ji6Var2.e = false;
                ji6Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr2 = ji6Var2.f;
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
