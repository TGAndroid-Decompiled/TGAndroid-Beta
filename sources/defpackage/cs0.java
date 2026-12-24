package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class cs0 implements Runnable {
    public final byte a;
    public final u22 b;

    public cs0(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override
    public final void run() {
        nx3 nx3Var;
        long j;
        i22 i22Var;
        q72 q72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.hide();
                return;
            case 1:
                if (u22Var.h1) {
                    nx3Var = u22Var.Y1;
                } else {
                    nx3Var = u22Var.N1;
                }
                if (nx3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(nx3Var.getText().toString().trim())) {
                    z = false;
                }
                u22Var.Z0(z);
                return;
            case 2:
                u22Var.s1(false);
                return;
            case 3:
                u22Var.s1(true);
                return;
            case 4:
                u22Var.s3 = false;
                u22Var.i1();
                return;
            case 5:
                u22Var.y = null;
                u22Var.E = (byte) 0;
                u22Var.d();
                return;
            case 6:
                u22 u22Var2 = this.b;
                py1 py1Var = u22Var2.m1;
                if (py1Var != null) {
                    j = py1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                w12 w12Var = u22Var2.R1;
                u22Var2.W1 = j2;
                w12Var.setEffect(j2);
                i22 i22Var2 = u22Var2.H1;
                if (i22Var2 != u22Var2.p1 && i22Var2 != u22Var2.w1) {
                    if (!i22Var2.W(false, 0, 0, j2, u22Var2.w0())) {
                        u22Var2.dismiss();
                    }
                } else {
                    z2 = u22Var2.R0(false, 0, 0, j2, u22Var2.w0());
                }
                py1 py1Var2 = u22Var2.m1;
                if (py1Var2 != null) {
                    py1Var2.f(!z2);
                    u22Var2.m1 = null;
                    return;
                }
                return;
            case 7:
                u22Var.z2 = null;
                i22 i22Var3 = u22Var.H1;
                if (i22Var3 != u22Var.p1 && (i22Var = u22Var.I1) != (q72Var = u22Var.w1) && i22Var3 != i22Var && i22Var3 != q72Var) {
                    u22Var.d.removeView(i22Var3);
                }
                u22Var.H1.setVisibility(8);
                u22Var.H1.C();
                u22Var.I1.U();
                i22 i22Var4 = u22Var.I1;
                u22Var.H1 = i22Var4;
                u22Var.I1 = null;
                int[] iArr = u22Var.f3.b;
                iArr[0] = iArr[1];
                if (u22Var.A3 == null && u22Var.z3 != u22.j1(i22Var4)) {
                    u22Var.B(u22Var.H1);
                }
                u22Var.M0();
                u22Var.p1(u22Var.H1);
                u22Var.T0(u22Var.h1, false);
                u22Var.E(true);
                u22Var.U();
                u22Var.Y3 = Integer.MAX_VALUE;
                u22Var.q1(u22Var.H1, 0);
                return;
            default:
                u22Var.V(true);
                e eVar = u22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
