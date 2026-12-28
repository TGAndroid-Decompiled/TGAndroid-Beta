package defpackage;

import android.widget.FrameLayout;
public final class ul6 implements Runnable {
    public final byte a;
    public final bm6 b;

    public ul6(bm6 bm6Var, byte b) {
        this.a = b;
        this.b = bm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        bm6 bm6Var = this.b;
        switch (b) {
            case 0:
                bm6Var.o();
                return;
            case 1:
                bm6Var.postDelayed(new ul6(bm6Var, (byte) 2), 150L);
                ul6 ul6Var = bm6Var.W;
                bm6Var.removeCallbacks(ul6Var);
                bm6Var.postDelayed(ul6Var, 3000L);
                bm6Var.V = true;
                return;
            case 2:
                zl6 zl6Var = bm6Var.a;
                zl6Var.e = false;
                zl6Var.f[0].requestFocus();
                while (true) {
                    hm2[] hm2VarArr = zl6Var.f;
                    if (i < hm2VarArr.length) {
                        hm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                bm6Var.postDelayed(new ul6(bm6Var, (byte) 5), 150L);
                return;
            case 4:
                am6 am6Var = bm6Var.U;
                bm6Var.V = false;
                int i3 = 0;
                while (true) {
                    hm2[] hm2VarArr2 = bm6Var.a.f;
                    if (i3 < hm2VarArr2.length) {
                        hm2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (am6Var.getCurrentView() != bm6Var.e) {
                        am6Var.showNext();
                        FrameLayout frameLayout = bm6Var.h;
                        if (bm6Var.f.getVisibility() != 0 && bm6Var.d0.J != 3 && !bm6Var.T) {
                            z = true;
                        }
                        nm.Y3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                zl6 zl6Var2 = bm6Var.a;
                zl6Var2.e = false;
                zl6Var2.f[0].requestFocus();
                while (true) {
                    hm2[] hm2VarArr3 = zl6Var2.f;
                    if (i2 < hm2VarArr3.length) {
                        hm2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                bm6Var.q(true);
                return;
            case 7:
                bm6Var.r();
                return;
            default:
                sa9 sa9Var = bm6Var.x;
                sa9Var.getAnimatedDrawable().J(0, false, false);
                sa9Var.d();
                zl6 zl6Var3 = bm6Var.a;
                if (zl6Var3 != null && zl6Var3.f != null) {
                    zl6Var3.setText("");
                    zl6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
