package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class gr0 implements Runnable {
    public final byte a;
    public final j22 b;

    public gr0(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override
    public final void run() {
        tv3 tv3Var;
        long j;
        x12 x12Var;
        c72 c72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.hide();
                return;
            case 1:
                if (j22Var.h1) {
                    tv3Var = j22Var.Y1;
                } else {
                    tv3Var = j22Var.N1;
                }
                if (tv3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(tv3Var.getText().toString().trim())) {
                    z = false;
                }
                j22Var.Z0(z);
                return;
            case 2:
                j22Var.s1(false);
                return;
            case 3:
                j22Var.s1(true);
                return;
            case 4:
                j22Var.s3 = false;
                j22Var.i1();
                return;
            case 5:
                j22Var.y = null;
                j22Var.E = (byte) 0;
                j22Var.d();
                return;
            case 6:
                j22 j22Var2 = this.b;
                dy1 dy1Var = j22Var2.m1;
                if (dy1Var != null) {
                    j = dy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                l12 l12Var = j22Var2.R1;
                j22Var2.W1 = j2;
                l12Var.setEffect(j2);
                x12 x12Var2 = j22Var2.H1;
                if (x12Var2 != j22Var2.p1 && x12Var2 != j22Var2.w1) {
                    if (!x12Var2.W(false, 0, 0, j2, j22Var2.w0())) {
                        j22Var2.dismiss();
                    }
                } else {
                    z2 = j22Var2.R0(false, 0, 0, j2, j22Var2.w0());
                }
                dy1 dy1Var2 = j22Var2.m1;
                if (dy1Var2 != null) {
                    dy1Var2.f(!z2);
                    j22Var2.m1 = null;
                    return;
                }
                return;
            case 7:
                j22Var.z2 = null;
                x12 x12Var3 = j22Var.H1;
                if (x12Var3 != j22Var.p1 && (x12Var = j22Var.I1) != (c72Var = j22Var.w1) && x12Var3 != x12Var && x12Var3 != c72Var) {
                    j22Var.d.removeView(x12Var3);
                }
                j22Var.H1.setVisibility(8);
                j22Var.H1.B();
                j22Var.I1.U();
                x12 x12Var4 = j22Var.I1;
                j22Var.H1 = x12Var4;
                j22Var.I1 = null;
                int[] iArr = j22Var.f3.b;
                iArr[0] = iArr[1];
                if (j22Var.A3 == null && j22Var.z3 != j22.j1(x12Var4)) {
                    j22Var.B(j22Var.H1);
                }
                j22Var.M0();
                j22Var.p1(j22Var.H1);
                j22Var.T0(j22Var.h1, false);
                j22Var.F(true);
                j22Var.V();
                j22Var.Y3 = Integer.MAX_VALUE;
                j22Var.q1(j22Var.H1, 0);
                return;
            default:
                j22Var.W(true);
                e eVar = j22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
