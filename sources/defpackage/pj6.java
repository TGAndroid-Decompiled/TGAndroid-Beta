package defpackage;

import android.widget.FrameLayout;
public final class pj6 implements Runnable {
    public final byte a;
    public final vj6 b;

    public pj6(vj6 vj6Var, byte b) {
        this.a = b;
        this.b = vj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                vj6Var.o();
                return;
            case 1:
                vj6Var.postDelayed(new pj6(vj6Var, (byte) 2), 150L);
                pj6 pj6Var = vj6Var.T;
                vj6Var.removeCallbacks(pj6Var);
                vj6Var.postDelayed(pj6Var, 3000L);
                vj6Var.S = true;
                return;
            case 2:
                tj6 tj6Var = vj6Var.a;
                tj6Var.e = false;
                tj6Var.f[0].requestFocus();
                while (true) {
                    jm2[] jm2VarArr = tj6Var.f;
                    if (i < jm2VarArr.length) {
                        jm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                vj6Var.postDelayed(new pj6(vj6Var, (byte) 5), 150L);
                return;
            case 4:
                uj6 uj6Var = vj6Var.R;
                vj6Var.S = false;
                int i3 = 0;
                while (true) {
                    jm2[] jm2VarArr2 = vj6Var.a.f;
                    if (i3 < jm2VarArr2.length) {
                        jm2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (uj6Var.getCurrentView() != vj6Var.e) {
                        uj6Var.showNext();
                        FrameLayout frameLayout = vj6Var.h;
                        if (vj6Var.f.getVisibility() != 0 && vj6Var.a0.G != 3 && !vj6Var.Q) {
                            z = true;
                        }
                        ul.V3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                tj6 tj6Var2 = vj6Var.a;
                tj6Var2.e = false;
                tj6Var2.f[0].requestFocus();
                while (true) {
                    jm2[] jm2VarArr3 = tj6Var2.f;
                    if (i2 < jm2VarArr3.length) {
                        jm2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                vj6Var.p(true);
                return;
            case 7:
                vj6Var.q();
                return;
            default:
                g99 g99Var = vj6Var.x;
                g99Var.getAnimatedDrawable().J(0, false, false);
                g99Var.d();
                tj6 tj6Var3 = vj6Var.a;
                if (tj6Var3 != null && tj6Var3.f != null) {
                    tj6Var3.setText("");
                    tj6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
