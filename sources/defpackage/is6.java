package defpackage;

import android.widget.FrameLayout;
public final class is6 implements Runnable {
    public final byte a;
    public final ps6 b;

    public is6(ps6 ps6Var, byte b) {
        this.a = b;
        this.b = ps6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        ps6 ps6Var = this.b;
        switch (b) {
            case 0:
                ps6Var.o();
                return;
            case 1:
                ps6Var.postDelayed(new is6(ps6Var, (byte) 2), 150L);
                is6 is6Var = ps6Var.W;
                ps6Var.removeCallbacks(is6Var);
                ps6Var.postDelayed(is6Var, 3000L);
                ps6Var.V = true;
                return;
            case 2:
                ms6 ms6Var = ps6Var.a;
                ms6Var.e = false;
                ms6Var.f[0].requestFocus();
                while (true) {
                    ep2[] ep2VarArr = ms6Var.f;
                    if (i < ep2VarArr.length) {
                        ep2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                ps6Var.postDelayed(new is6(ps6Var, (byte) 5), 150L);
                return;
            case 4:
                ns6 ns6Var = ps6Var.U;
                ps6Var.V = false;
                int i3 = 0;
                while (true) {
                    ep2[] ep2VarArr2 = ps6Var.a.f;
                    if (i3 < ep2VarArr2.length) {
                        ep2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (ns6Var.getCurrentView() != ps6Var.e) {
                        ns6Var.showNext();
                        FrameLayout frameLayout = ps6Var.h;
                        if (ps6Var.f.getVisibility() != 0 && ps6Var.d0.J != 3 && !ps6Var.T) {
                            z = true;
                        }
                        cn.X3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                ms6 ms6Var2 = ps6Var.a;
                ms6Var2.e = false;
                ms6Var2.f[0].requestFocus();
                while (true) {
                    ep2[] ep2VarArr3 = ms6Var2.f;
                    if (i2 < ep2VarArr3.length) {
                        ep2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                ps6Var.p(true);
                return;
            case 7:
                ps6Var.q();
                return;
            default:
                yj9 yj9Var = ps6Var.x;
                yj9Var.getAnimatedDrawable().J(0, false, false);
                yj9Var.d();
                ms6 ms6Var3 = ps6Var.a;
                if (ms6Var3 != null && ms6Var3.f != null) {
                    ms6Var3.setText("");
                    ms6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
