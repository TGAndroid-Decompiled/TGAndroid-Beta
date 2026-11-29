package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class vr0 implements Runnable {
    public final byte a;
    public final o22 b;

    public vr0(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    @Override
    public final void run() {
        qv3 qv3Var;
        long j;
        g22 g22Var;
        f72 f72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                o22Var.hide();
                return;
            case 1:
                if (o22Var.W1) {
                    qv3Var = o22Var.M2;
                } else {
                    qv3Var = o22Var.B2;
                }
                if (qv3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(qv3Var.getText().toString().trim())) {
                    z = false;
                }
                o22Var.x1(z);
                return;
            case 2:
                o22Var.A0 = null;
                o22Var.B0 = (byte) 0;
                o22Var.H();
                return;
            case 3:
                o22 o22Var2 = this.b;
                py1 py1Var = o22Var2.b2;
                if (py1Var != null) {
                    j = py1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                v12 v12Var = o22Var2.F2;
                o22Var2.K2 = j2;
                v12Var.setEffect(j2);
                g22 g22Var2 = o22Var2.v2;
                if (g22Var2 != o22Var2.d2 && g22Var2 != o22Var2.k2) {
                    if (!g22Var2.K(false, 0, 0, j2, o22Var2.b1())) {
                        o22Var2.dismiss();
                    }
                } else {
                    z2 = o22Var2.q1(false, 0, 0, j2, o22Var2.b1());
                }
                py1 py1Var2 = o22Var2.b2;
                if (py1Var2 != null) {
                    py1Var2.f(!z2);
                    o22Var2.b2 = null;
                    return;
                }
                return;
            case 4:
                o22Var.p1();
                return;
            case 5:
                o22Var.a(true);
                e eVar = o22Var.Z1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            default:
                o22Var.q3 = null;
                g22 g22Var3 = o22Var.v2;
                if (g22Var3 != o22Var.d2 && (g22Var = o22Var.w2) != (f72Var = o22Var.k2) && g22Var3 != g22Var && g22Var3 != f72Var) {
                    o22Var.b.removeView(g22Var3);
                }
                o22Var.v2.setVisibility(8);
                o22Var.v2.t();
                o22Var.w2.I();
                o22Var.v2 = o22Var.w2;
                o22Var.w2 = null;
                int[] iArr = o22Var.Y3;
                iArr[0] = iArr[1];
                o22Var.r1(o22Var.W1, false);
                o22Var.H1();
                return;
        }
    }
}
