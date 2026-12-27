package defpackage;

import android.widget.FrameLayout;
public final class bs6 implements Runnable {
    public final byte a;
    public final js6 b;

    public bs6(js6 js6Var, byte b) {
        this.a = b;
        this.b = js6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        js6 js6Var = this.b;
        switch (b) {
            case 0:
                js6Var.o();
                return;
            case 1:
                js6Var.postDelayed(new bs6(js6Var, (byte) 2), 150L);
                bs6 bs6Var = js6Var.W;
                js6Var.removeCallbacks(bs6Var);
                js6Var.postDelayed(bs6Var, 3000L);
                js6Var.V = true;
                return;
            case 2:
                gs6 gs6Var = js6Var.a;
                gs6Var.e = false;
                gs6Var.f[0].requestFocus();
                while (true) {
                    wo2[] wo2VarArr = gs6Var.f;
                    if (i < wo2VarArr.length) {
                        wo2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                js6Var.postDelayed(new bs6(js6Var, (byte) 5), 150L);
                return;
            case 4:
                hs6 hs6Var = js6Var.U;
                js6Var.V = false;
                int i3 = 0;
                while (true) {
                    wo2[] wo2VarArr2 = js6Var.a.f;
                    if (i3 < wo2VarArr2.length) {
                        wo2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (hs6Var.getCurrentView() != js6Var.e) {
                        hs6Var.showNext();
                        FrameLayout frameLayout = js6Var.h;
                        if (js6Var.f.getVisibility() != 0 && js6Var.d0.J != 3 && !js6Var.T) {
                            z = true;
                        }
                        an.Y3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                gs6 gs6Var2 = js6Var.a;
                gs6Var2.e = false;
                gs6Var2.f[0].requestFocus();
                while (true) {
                    wo2[] wo2VarArr3 = gs6Var2.f;
                    if (i2 < wo2VarArr3.length) {
                        wo2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                js6Var.p(true);
                return;
            case 7:
                js6Var.q();
                return;
            default:
                tj9 tj9Var = js6Var.x;
                tj9Var.getAnimatedDrawable().J(0, false, false);
                tj9Var.d();
                gs6 gs6Var3 = js6Var.a;
                if (gs6Var3 != null && gs6Var3.f != null) {
                    gs6Var3.setText("");
                    gs6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
