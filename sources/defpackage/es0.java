package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class es0 implements Runnable {
    public final byte a;
    public final b32 b;

    public es0(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void run() {
        vw3 vw3Var;
        long j;
        p22 p22Var;
        v72 v72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.hide();
                return;
            case 1:
                if (b32Var.h1) {
                    vw3Var = b32Var.Y1;
                } else {
                    vw3Var = b32Var.N1;
                }
                if (vw3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(vw3Var.getText().toString().trim())) {
                    z = false;
                }
                b32Var.Z0(z);
                return;
            case 2:
                b32Var.s1(false);
                return;
            case 3:
                b32Var.s1(true);
                return;
            case 4:
                b32Var.s3 = false;
                b32Var.i1();
                return;
            case 5:
                b32Var.y = null;
                b32Var.E = (byte) 0;
                b32Var.d();
                return;
            case 6:
                b32 b32Var2 = this.b;
                wy1 wy1Var = b32Var2.m1;
                if (wy1Var != null) {
                    j = wy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                d22 d22Var = b32Var2.R1;
                b32Var2.W1 = j2;
                d22Var.setEffect(j2);
                p22 p22Var2 = b32Var2.H1;
                if (p22Var2 != b32Var2.p1 && p22Var2 != b32Var2.w1) {
                    if (!p22Var2.W(false, 0, 0, j2, b32Var2.w0())) {
                        b32Var2.dismiss();
                    }
                } else {
                    z2 = b32Var2.R0(false, 0, 0, j2, b32Var2.w0());
                }
                wy1 wy1Var2 = b32Var2.m1;
                if (wy1Var2 != null) {
                    wy1Var2.f(!z2);
                    b32Var2.m1 = null;
                    return;
                }
                return;
            case 7:
                b32Var.z2 = null;
                p22 p22Var3 = b32Var.H1;
                if (p22Var3 != b32Var.p1 && (p22Var = b32Var.I1) != (v72Var = b32Var.w1) && p22Var3 != p22Var && p22Var3 != v72Var) {
                    b32Var.d.removeView(p22Var3);
                }
                b32Var.H1.setVisibility(8);
                b32Var.H1.B();
                b32Var.I1.U();
                p22 p22Var4 = b32Var.I1;
                b32Var.H1 = p22Var4;
                b32Var.I1 = null;
                int[] iArr = b32Var.f3.b;
                iArr[0] = iArr[1];
                if (b32Var.A3 == null && b32Var.z3 != b32.j1(p22Var4)) {
                    b32Var.B(b32Var.H1);
                }
                b32Var.M0();
                b32Var.p1(b32Var.H1);
                b32Var.T0(b32Var.h1, false);
                b32Var.E(true);
                b32Var.V();
                b32Var.Y3 = Integer.MAX_VALUE;
                b32Var.q1(b32Var.H1, 0);
                return;
            default:
                b32Var.W(true);
                e eVar = b32Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
