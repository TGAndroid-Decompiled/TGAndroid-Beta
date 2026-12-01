package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class nc2 implements Runnable {
    public final byte a;
    public final yc2 b;

    public nc2(yc2 yc2Var, byte b) {
        this.a = b;
        this.b = yc2Var;
    }

    @Override
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                sc2 sc2Var = this.b.fb;
                if (sc2Var != null) {
                    sc2Var.q();
                    return;
                }
                return;
            default:
                yc2 yc2Var = this.b;
                nc2 nc2Var = yc2Var.Jb;
                z77 z77Var = yc2Var.Q5;
                if (z77Var != null && (z2 = yc2Var.z2(z77Var)) != yc2Var.h3) {
                    yc2Var.h3 = z2;
                    if (!z2) {
                        gl.e3(nc2Var, 1000L);
                        yc2Var.sb = true;
                        int M = yc2Var.b7 - gl.M(91.0f);
                        yc2Var.e3 = new StaticLayout(TextUtils.ellipsize(ue6.M0(2131753951, null), zsb.H2, M, TextUtils.TruncateAt.END), zsb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        z77 z77Var2 = yc2Var.Q5;
                        yc2Var.Q5 = null;
                        yc2Var.z3(z77Var2, yc2Var.L, yc2Var.G, yc2Var.F, yc2Var.H, false);
                    }
                }
                if (yc2Var.h3) {
                    yc2Var.invalidate();
                    yc2Var.sb = false;
                    return;
                }
                RectF rectF = yc2Var.c4;
                yc2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (yc2Var.sb) {
                    gl.e3(nc2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
