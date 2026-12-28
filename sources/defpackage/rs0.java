package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class rs0 implements Runnable {
    public final byte a;
    public final v22 b;

    public rs0(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override
    public final void run() {
        zx3 zx3Var;
        long j;
        j22 j22Var;
        o72 o72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                v22Var.hide();
                return;
            case 1:
                if (v22Var.k1) {
                    zx3Var = v22Var.b2;
                } else {
                    zx3Var = v22Var.Q1;
                }
                if (zx3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(zx3Var.getText().toString().trim())) {
                    z = false;
                }
                v22Var.Z0(z);
                return;
            case 2:
                v22Var.s1(false);
                return;
            case 3:
                v22Var.s1(true);
                return;
            case 4:
                v22Var.v3 = false;
                v22Var.i1();
                return;
            case 5:
                v22Var.y = null;
                v22Var.H = (byte) 0;
                v22Var.d();
                return;
            case 6:
                v22 v22Var2 = this.b;
                ry1 ry1Var = v22Var2.p1;
                if (ry1Var != null) {
                    j = ry1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                z12 z12Var = v22Var2.U1;
                v22Var2.Z1 = j2;
                z12Var.setEffect(j2);
                j22 j22Var2 = v22Var2.K1;
                if (j22Var2 != v22Var2.s1 && j22Var2 != v22Var2.z1) {
                    if (!j22Var2.W(false, 0, 0, j2, v22Var2.w0())) {
                        v22Var2.dismiss();
                    }
                } else {
                    z2 = v22Var2.R0(false, 0, 0, j2, v22Var2.w0());
                }
                ry1 ry1Var2 = v22Var2.p1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!z2);
                    v22Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                v22Var.C2 = null;
                j22 j22Var3 = v22Var.K1;
                if (j22Var3 != v22Var.s1 && (j22Var = v22Var.L1) != (o72Var = v22Var.z1) && j22Var3 != j22Var && j22Var3 != o72Var) {
                    v22Var.d.removeView(j22Var3);
                }
                v22Var.K1.setVisibility(8);
                v22Var.K1.B();
                v22Var.L1.U();
                j22 j22Var4 = v22Var.L1;
                v22Var.K1 = j22Var4;
                v22Var.L1 = null;
                int[] iArr = v22Var.i3.b;
                iArr[0] = iArr[1];
                if (v22Var.D3 == null && v22Var.C3 != v22.j1(j22Var4)) {
                    v22Var.A(v22Var.K1);
                }
                v22Var.M0();
                v22Var.p1(v22Var.K1);
                v22Var.T0(v22Var.k1, false);
                v22Var.D(true);
                v22Var.U();
                v22Var.b4 = Integer.MAX_VALUE;
                v22Var.q1(v22Var.K1, 0);
                return;
            default:
                v22Var.V(true);
                e eVar = v22Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
