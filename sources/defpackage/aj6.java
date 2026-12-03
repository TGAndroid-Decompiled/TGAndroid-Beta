package defpackage;

import android.widget.FrameLayout;
public final class aj6 implements Runnable {
    public final byte a;
    public final gj6 b;

    public aj6(gj6 gj6Var, byte b) {
        this.a = b;
        this.b = gj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        gj6 gj6Var = this.b;
        switch (b) {
            case 0:
                gj6Var.o();
                return;
            case 1:
                gj6Var.postDelayed(new aj6(gj6Var, (byte) 2), 150L);
                aj6 aj6Var = gj6Var.T;
                gj6Var.removeCallbacks(aj6Var);
                gj6Var.postDelayed(aj6Var, 3000L);
                gj6Var.S = true;
                return;
            case 2:
                ej6 ej6Var = gj6Var.a;
                ej6Var.e = false;
                ej6Var.f[0].requestFocus();
                while (true) {
                    fm2[] fm2VarArr = ej6Var.f;
                    if (i < fm2VarArr.length) {
                        fm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                gj6Var.postDelayed(new aj6(gj6Var, (byte) 5), 150L);
                return;
            case 4:
                fj6 fj6Var = gj6Var.R;
                gj6Var.S = false;
                int i3 = 0;
                while (true) {
                    fm2[] fm2VarArr2 = gj6Var.a.f;
                    if (i3 < fm2VarArr2.length) {
                        fm2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (fj6Var.getCurrentView() != gj6Var.e) {
                        fj6Var.showNext();
                        FrameLayout frameLayout = gj6Var.h;
                        if (gj6Var.f.getVisibility() != 0 && gj6Var.a0.G != 3 && !gj6Var.Q) {
                            z = true;
                        }
                        pl.V3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                ej6 ej6Var2 = gj6Var.a;
                ej6Var2.e = false;
                ej6Var2.f[0].requestFocus();
                while (true) {
                    fm2[] fm2VarArr3 = ej6Var2.f;
                    if (i2 < fm2VarArr3.length) {
                        fm2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                gj6Var.p(true);
                return;
            case 7:
                gj6Var.q();
                return;
            default:
                o79 o79Var = gj6Var.x;
                o79Var.getAnimatedDrawable().J(0, false, false);
                o79Var.d();
                ej6 ej6Var3 = gj6Var.a;
                if (ej6Var3 != null && ej6Var3.f != null) {
                    ej6Var3.setText("");
                    ej6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
