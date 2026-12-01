package defpackage;

import android.widget.FrameLayout;
public final class ei6 implements Runnable {
    public final byte a;
    public final ki6 b;

    public ei6(ki6 ki6Var, byte b) {
        this.a = b;
        this.b = ki6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        ki6 ki6Var = this.b;
        switch (b) {
            case 0:
                ki6Var.o();
                return;
            case 1:
                ki6Var.postDelayed(new ei6(ki6Var, (byte) 2), 150L);
                ei6 ei6Var = ki6Var.T;
                ki6Var.removeCallbacks(ei6Var);
                ki6Var.postDelayed(ei6Var, 3000L);
                ki6Var.S = true;
                return;
            case 2:
                ii6 ii6Var = ki6Var.a;
                ii6Var.e = false;
                ii6Var.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr = ii6Var.f;
                    if (i < rl2VarArr.length) {
                        rl2VarArr[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                ki6Var.postDelayed(new ei6(ki6Var, (byte) 5), 150L);
                return;
            case 4:
                ji6 ji6Var = ki6Var.R;
                ki6Var.S = false;
                int i3 = 0;
                while (true) {
                    rl2[] rl2VarArr2 = ki6Var.a.f;
                    if (i3 < rl2VarArr2.length) {
                        rl2VarArr2[i3].A(0.0f);
                        i3++;
                    } else if (ji6Var.getCurrentView() != ki6Var.e) {
                        ji6Var.showNext();
                        FrameLayout frameLayout = ki6Var.h;
                        if (ki6Var.f.getVisibility() != 0 && ki6Var.a0.G != 3 && !ki6Var.Q) {
                            z = true;
                        }
                        gl.U3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                ii6 ii6Var2 = ki6Var.a;
                ii6Var2.e = false;
                ii6Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr3 = ii6Var2.f;
                    if (i2 < rl2VarArr3.length) {
                        rl2VarArr3[i2].A(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                ki6Var.p(true);
                return;
            case 7:
                ki6Var.q();
                return;
            default:
                w69 w69Var = ki6Var.x;
                w69Var.getAnimatedDrawable().I(0, false, false);
                w69Var.d();
                ii6 ii6Var3 = ki6Var.a;
                if (ii6Var3 != null && ii6Var3.f != null) {
                    ii6Var3.setText("");
                    ii6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
