package defpackage;

import android.widget.FrameLayout;
public final class tk6 implements Runnable {
    public final byte a;
    public final zk6 b;

    public tk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                zk6Var.o();
                return;
            case 1:
                zk6Var.postDelayed(new tk6(zk6Var, (byte) 2), 150L);
                tk6 tk6Var = zk6Var.T;
                zk6Var.removeCallbacks(tk6Var);
                zk6Var.postDelayed(tk6Var, 3000L);
                zk6Var.S = true;
                return;
            case 2:
                xk6 xk6Var = zk6Var.a;
                xk6Var.e = false;
                xk6Var.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr = xk6Var.f;
                    if (i < nm2VarArr.length) {
                        nm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                zk6Var.postDelayed(new tk6(zk6Var, (byte) 5), 150L);
                return;
            case 4:
                yk6 yk6Var = zk6Var.R;
                zk6Var.S = false;
                int i3 = 0;
                while (true) {
                    nm2[] nm2VarArr2 = zk6Var.a.f;
                    if (i3 < nm2VarArr2.length) {
                        nm2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (yk6Var.getCurrentView() != zk6Var.e) {
                        yk6Var.showNext();
                        FrameLayout frameLayout = zk6Var.h;
                        if (zk6Var.f.getVisibility() != 0 && zk6Var.a0.G != 3 && !zk6Var.Q) {
                            z = true;
                        }
                        am.W3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                xk6 xk6Var2 = zk6Var.a;
                xk6Var2.e = false;
                xk6Var2.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr3 = xk6Var2.f;
                    if (i2 < nm2VarArr3.length) {
                        nm2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                zk6Var.p(true);
                return;
            case 7:
                zk6Var.q();
                return;
            default:
                ca9 ca9Var = zk6Var.x;
                ca9Var.getAnimatedDrawable().J(0, false, false);
                ca9Var.d();
                xk6 xk6Var3 = zk6Var.a;
                if (xk6Var3 != null && xk6Var3.f != null) {
                    xk6Var3.setText("");
                    xk6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
