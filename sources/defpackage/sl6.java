package defpackage;

import android.widget.FrameLayout;
public final class sl6 implements Runnable {
    public final byte a;
    public final yl6 b;

    public sl6(yl6 yl6Var, byte b) {
        this.a = b;
        this.b = yl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        yl6 yl6Var = this.b;
        switch (b) {
            case 0:
                yl6Var.o();
                return;
            case 1:
                yl6Var.postDelayed(new sl6(yl6Var, (byte) 2), 150L);
                sl6 sl6Var = yl6Var.T;
                yl6Var.removeCallbacks(sl6Var);
                yl6Var.postDelayed(sl6Var, 3000L);
                yl6Var.S = true;
                return;
            case 2:
                wl6 wl6Var = yl6Var.a;
                wl6Var.e = false;
                wl6Var.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr = wl6Var.f;
                    if (i < zm2VarArr.length) {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                yl6Var.postDelayed(new sl6(yl6Var, (byte) 5), 150L);
                return;
            case 4:
                xl6 xl6Var = yl6Var.R;
                yl6Var.S = false;
                int i3 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = yl6Var.a.f;
                    if (i3 < zm2VarArr2.length) {
                        zm2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (xl6Var.getCurrentView() != yl6Var.e) {
                        xl6Var.showNext();
                        FrameLayout frameLayout = yl6Var.h;
                        if (yl6Var.f.getVisibility() != 0 && yl6Var.a0.G != 3 && !yl6Var.Q) {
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
                wl6 wl6Var2 = yl6Var.a;
                wl6Var2.e = false;
                wl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = wl6Var2.f;
                    if (i2 < zm2VarArr3.length) {
                        zm2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                yl6Var.p(true);
                return;
            case 7:
                yl6Var.q();
                return;
            default:
                hb9 hb9Var = yl6Var.x;
                hb9Var.getAnimatedDrawable().J(0, false, false);
                hb9Var.d();
                wl6 wl6Var3 = yl6Var.a;
                if (wl6Var3 != null && wl6Var3.f != null) {
                    wl6Var3.setText("");
                    wl6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
