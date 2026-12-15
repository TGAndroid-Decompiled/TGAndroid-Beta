package defpackage;

import android.widget.FrameLayout;
public final class pl6 implements Runnable {
    public final byte a;
    public final vl6 b;

    public pl6(vl6 vl6Var, byte b) {
        this.a = b;
        this.b = vl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        vl6 vl6Var = this.b;
        switch (b) {
            case 0:
                vl6Var.o();
                return;
            case 1:
                vl6Var.postDelayed(new pl6(vl6Var, (byte) 2), 150L);
                pl6 pl6Var = vl6Var.T;
                vl6Var.removeCallbacks(pl6Var);
                vl6Var.postDelayed(pl6Var, 3000L);
                vl6Var.S = true;
                return;
            case 2:
                tl6 tl6Var = vl6Var.a;
                tl6Var.e = false;
                tl6Var.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr = tl6Var.f;
                    if (i < zm2VarArr.length) {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                vl6Var.postDelayed(new pl6(vl6Var, (byte) 5), 150L);
                return;
            case 4:
                ul6 ul6Var = vl6Var.R;
                vl6Var.S = false;
                int i3 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = vl6Var.a.f;
                    if (i3 < zm2VarArr2.length) {
                        zm2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (ul6Var.getCurrentView() != vl6Var.e) {
                        ul6Var.showNext();
                        FrameLayout frameLayout = vl6Var.h;
                        if (vl6Var.f.getVisibility() != 0 && vl6Var.a0.G != 3 && !vl6Var.Q) {
                            z = true;
                        }
                        bm.W3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                tl6 tl6Var2 = vl6Var.a;
                tl6Var2.e = false;
                tl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = tl6Var2.f;
                    if (i2 < zm2VarArr3.length) {
                        zm2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                vl6Var.p(true);
                return;
            case 7:
                vl6Var.q();
                return;
            default:
                db9 db9Var = vl6Var.x;
                db9Var.getAnimatedDrawable().J(0, false, false);
                db9Var.d();
                tl6 tl6Var3 = vl6Var.a;
                if (tl6Var3 != null && tl6Var3.f != null) {
                    tl6Var3.setText("");
                    tl6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
