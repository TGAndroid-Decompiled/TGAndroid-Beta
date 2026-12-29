package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class rs0 implements Runnable {
    public final byte a;
    public final w22 b;

    public rs0(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void run() {
        ay3 ay3Var;
        long j;
        k22 k22Var;
        p72 p72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.hide();
                return;
            case 1:
                if (w22Var.k1) {
                    ay3Var = w22Var.b2;
                } else {
                    ay3Var = w22Var.Q1;
                }
                if (ay3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(ay3Var.getText().toString().trim())) {
                    z = false;
                }
                w22Var.Z0(z);
                return;
            case 2:
                w22Var.s1(false);
                return;
            case 3:
                w22Var.s1(true);
                return;
            case 4:
                w22Var.v3 = false;
                w22Var.i1();
                return;
            case 5:
                w22Var.y = null;
                w22Var.H = (byte) 0;
                w22Var.d();
                return;
            case 6:
                w22 w22Var2 = this.b;
                sy1 sy1Var = w22Var2.p1;
                if (sy1Var != null) {
                    j = sy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                a22 a22Var = w22Var2.U1;
                w22Var2.Z1 = j2;
                a22Var.setEffect(j2);
                k22 k22Var2 = w22Var2.K1;
                if (k22Var2 != w22Var2.s1 && k22Var2 != w22Var2.z1) {
                    if (!k22Var2.X(false, 0, 0, j2, w22Var2.w0())) {
                        w22Var2.dismiss();
                    }
                } else {
                    z2 = w22Var2.R0(false, 0, 0, j2, w22Var2.w0());
                }
                sy1 sy1Var2 = w22Var2.p1;
                if (sy1Var2 != null) {
                    sy1Var2.f(!z2);
                    w22Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                w22Var.C2 = null;
                k22 k22Var3 = w22Var.K1;
                if (k22Var3 != w22Var.s1 && (k22Var = w22Var.L1) != (p72Var = w22Var.z1) && k22Var3 != k22Var && k22Var3 != p72Var) {
                    w22Var.d.removeView(k22Var3);
                }
                w22Var.K1.setVisibility(8);
                w22Var.K1.B();
                w22Var.L1.U();
                k22 k22Var4 = w22Var.L1;
                w22Var.K1 = k22Var4;
                w22Var.L1 = null;
                int[] iArr = w22Var.i3.b;
                iArr[0] = iArr[1];
                if (w22Var.D3 == null && w22Var.C3 != w22.j1(k22Var4)) {
                    w22Var.A(w22Var.K1);
                }
                w22Var.M0();
                w22Var.p1(w22Var.K1);
                w22Var.T0(w22Var.k1, false);
                w22Var.D(true);
                w22Var.U();
                w22Var.b4 = Integer.MAX_VALUE;
                w22Var.q1(w22Var.K1, 0);
                return;
            default:
                w22Var.W(true);
                e eVar = w22Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
