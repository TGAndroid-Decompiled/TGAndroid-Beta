package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class bd2 implements Runnable {
    public final byte a;
    public final od2 b;

    public bd2(od2 od2Var, byte b) {
        this.a = b;
        this.b = od2Var;
    }

    @Override
    public final void run() {
        boolean I2;
        switch (this.a) {
            case 0:
                hd2 hd2Var = this.b.rb;
                if (hd2Var != null) {
                    hd2Var.t();
                    return;
                }
                return;
            default:
                od2 od2Var = this.b;
                bd2 bd2Var = od2Var.Vb;
                xa7 xa7Var = od2Var.W5;
                if (xa7Var != null && (I2 = od2Var.I2(xa7Var)) != od2Var.n3) {
                    od2Var.n3 = I2;
                    if (!I2) {
                        nm.i3(bd2Var, 1000L);
                        od2Var.Eb = true;
                        int M = od2Var.j7 - nm.M(91.0f);
                        od2Var.k3 = new StaticLayout(TextUtils.ellipsize(ki6.M0(2131753919, null), aje.B2, M, TextUtils.TruncateAt.END), aje.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        xa7 xa7Var2 = od2Var.W5;
                        od2Var.W5 = null;
                        od2Var.M3(xa7Var2, od2Var.N, od2Var.I, od2Var.H, od2Var.J);
                    }
                }
                if (od2Var.n3) {
                    od2Var.invalidate();
                    od2Var.Eb = false;
                    return;
                }
                RectF rectF = od2Var.i4;
                od2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (od2Var.Eb) {
                    nm.i3(bd2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
