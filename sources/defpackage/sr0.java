package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class sr0 implements Runnable {
    public final byte a;
    public final w22 b;

    public sr0(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void run() {
        nw3 nw3Var;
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
                if (w22Var.h1) {
                    nw3Var = w22Var.Y1;
                } else {
                    nw3Var = w22Var.N1;
                }
                if (nw3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(nw3Var.getText().toString().trim())) {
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
                w22Var.s3 = false;
                w22Var.i1();
                return;
            case 5:
                w22Var.y = null;
                w22Var.E = (byte) 0;
                w22Var.d();
                return;
            case 6:
                w22 w22Var2 = this.b;
                qy1 qy1Var = w22Var2.m1;
                if (qy1Var != null) {
                    j = qy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                y12 y12Var = w22Var2.R1;
                w22Var2.W1 = j2;
                y12Var.setEffect(j2);
                k22 k22Var2 = w22Var2.H1;
                if (k22Var2 != w22Var2.p1 && k22Var2 != w22Var2.w1) {
                    if (!k22Var2.W(false, 0, 0, j2, w22Var2.w0())) {
                        w22Var2.dismiss();
                    }
                } else {
                    z2 = w22Var2.R0(false, 0, 0, j2, w22Var2.w0());
                }
                qy1 qy1Var2 = w22Var2.m1;
                if (qy1Var2 != null) {
                    qy1Var2.f(!z2);
                    w22Var2.m1 = null;
                    return;
                }
                return;
            case 7:
                w22Var.z2 = null;
                k22 k22Var3 = w22Var.H1;
                if (k22Var3 != w22Var.p1 && (k22Var = w22Var.I1) != (p72Var = w22Var.w1) && k22Var3 != k22Var && k22Var3 != p72Var) {
                    w22Var.d.removeView(k22Var3);
                }
                w22Var.H1.setVisibility(8);
                w22Var.H1.A();
                w22Var.I1.U();
                k22 k22Var4 = w22Var.I1;
                w22Var.H1 = k22Var4;
                w22Var.I1 = null;
                int[] iArr = w22Var.f3.b;
                iArr[0] = iArr[1];
                if (w22Var.A3 == null && w22Var.z3 != w22.j1(k22Var4)) {
                    w22Var.A(w22Var.H1);
                }
                w22Var.M0();
                w22Var.p1(w22Var.H1);
                w22Var.T0(w22Var.h1, false);
                w22Var.E(true);
                w22Var.V();
                w22Var.Y3 = Integer.MAX_VALUE;
                w22Var.q1(w22Var.H1, 0);
                return;
            default:
                w22Var.W(true);
                e eVar = w22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
