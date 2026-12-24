package defpackage;
public final class gt6 implements Runnable {
    public final byte a;
    public final it6 b;

    public gt6(it6 it6Var, byte b) {
        this.a = b;
        this.b = it6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        it6 it6Var = this.b;
        switch (b) {
            case 0:
                yj9 yj9Var = it6Var.e;
                yj9Var.getAnimatedDrawable().J(0, false, false);
                yj9Var.d();
                ms6 ms6Var = it6Var.a;
                if (ms6Var != null) {
                    ms6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                it6Var.x = false;
                while (true) {
                    ep2[] ep2VarArr = it6Var.a.f;
                    if (i < ep2VarArr.length) {
                        ep2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                it6Var.postDelayed(new gt6(it6Var, (byte) 3), 150L);
                gt6 gt6Var = it6Var.y;
                it6Var.removeCallbacks(gt6Var);
                it6Var.postDelayed(gt6Var, 3000L);
                it6Var.x = true;
                return;
            default:
                ms6 ms6Var2 = it6Var.a;
                ms6Var2.e = false;
                ms6Var2.f[0].requestFocus();
                while (true) {
                    ep2[] ep2VarArr2 = ms6Var2.f;
                    if (i < ep2VarArr2.length) {
                        ep2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
