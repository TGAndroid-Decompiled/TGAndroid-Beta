package defpackage;

import android.widget.FrameLayout;
public final class kj6 implements Runnable {
    public final byte a;
    public final qj6 b;

    public kj6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.o();
                return;
            case 1:
                qj6Var.postDelayed(new kj6(qj6Var, (byte) 2), 150L);
                kj6 kj6Var = qj6Var.T;
                qj6Var.removeCallbacks(kj6Var);
                qj6Var.postDelayed(kj6Var, 3000L);
                qj6Var.S = true;
                return;
            case 2:
                oj6 oj6Var = qj6Var.a;
                oj6Var.e = false;
                oj6Var.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr = oj6Var.f;
                    if (i < em2VarArr.length) {
                        em2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                qj6Var.postDelayed(new kj6(qj6Var, (byte) 5), 150L);
                return;
            case 4:
                pj6 pj6Var = qj6Var.R;
                qj6Var.S = false;
                int i3 = 0;
                while (true) {
                    em2[] em2VarArr2 = qj6Var.a.f;
                    if (i3 < em2VarArr2.length) {
                        em2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (pj6Var.getCurrentView() != qj6Var.e) {
                        pj6Var.showNext();
                        FrameLayout frameLayout = qj6Var.h;
                        if (qj6Var.f.getVisibility() != 0 && qj6Var.a0.G != 3 && !qj6Var.Q) {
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
                oj6 oj6Var2 = qj6Var.a;
                oj6Var2.e = false;
                oj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr3 = oj6Var2.f;
                    if (i2 < em2VarArr3.length) {
                        em2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                qj6Var.p(true);
                return;
            case 7:
                qj6Var.q();
                return;
            default:
                x89 x89Var = qj6Var.x;
                x89Var.getAnimatedDrawable().J(0, false, false);
                x89Var.d();
                oj6 oj6Var3 = qj6Var.a;
                if (oj6Var3 != null && oj6Var3.f != null) {
                    oj6Var3.setText("");
                    oj6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
