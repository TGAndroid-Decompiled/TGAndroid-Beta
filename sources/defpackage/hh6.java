package defpackage;

import android.widget.FrameLayout;
public final class hh6 implements Runnable {
    public final byte a;
    public final nh6 b;

    public hh6(nh6 nh6Var, byte b) {
        this.a = b;
        this.b = nh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        nh6 nh6Var = this.b;
        switch (b) {
            case 0:
                nh6Var.o();
                return;
            case 1:
                nh6Var.postDelayed(new hh6(nh6Var, (byte) 2), 150L);
                hh6 hh6Var = nh6Var.T;
                nh6Var.removeCallbacks(hh6Var);
                nh6Var.postDelayed(hh6Var, 3000L);
                nh6Var.S = true;
                return;
            case 2:
                lh6 lh6Var = nh6Var.a;
                lh6Var.e = false;
                lh6Var.f[0].requestFocus();
                while (true) {
                    yk2[] yk2VarArr = lh6Var.f;
                    if (i < yk2VarArr.length) {
                        yk2VarArr[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                nh6Var.postDelayed(new hh6(nh6Var, (byte) 5), 150L);
                return;
            case 4:
                mh6 mh6Var = nh6Var.R;
                nh6Var.S = false;
                int i3 = 0;
                while (true) {
                    yk2[] yk2VarArr2 = nh6Var.a.f;
                    if (i3 < yk2VarArr2.length) {
                        yk2VarArr2[i3].A(0.0f);
                        i3++;
                    } else if (mh6Var.getCurrentView() != nh6Var.e) {
                        mh6Var.showNext();
                        FrameLayout frameLayout = nh6Var.h;
                        if (nh6Var.f.getVisibility() != 0 && nh6Var.a0.G != 3 && !nh6Var.Q) {
                            z = true;
                        }
                        hl.U3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                lh6 lh6Var2 = nh6Var.a;
                lh6Var2.e = false;
                lh6Var2.f[0].requestFocus();
                while (true) {
                    yk2[] yk2VarArr3 = lh6Var2.f;
                    if (i2 < yk2VarArr3.length) {
                        yk2VarArr3[i2].A(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                nh6Var.p(true);
                return;
            case 7:
                nh6Var.q();
                return;
            default:
                s59 s59Var = nh6Var.x;
                s59Var.getAnimatedDrawable().I(0, false, false);
                s59Var.d();
                lh6 lh6Var3 = nh6Var.a;
                if (lh6Var3 != null && lh6Var3.f != null) {
                    lh6Var3.setText("");
                    lh6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
