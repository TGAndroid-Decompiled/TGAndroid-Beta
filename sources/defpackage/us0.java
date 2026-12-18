package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class us0 implements Runnable {
    public final byte a;
    public final d42 b;

    public us0(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void run() {
        yz3 yz3Var;
        long j;
        r32 r32Var;
        y82 y82Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.hide();
                return;
            case 1:
                if (d42Var.k1) {
                    yz3Var = d42Var.b2;
                } else {
                    yz3Var = d42Var.Q1;
                }
                if (yz3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(yz3Var.getText().toString().trim())) {
                    z = false;
                }
                d42Var.Z0(z);
                return;
            case 2:
                d42Var.s1(false);
                return;
            case 3:
                d42Var.s1(true);
                return;
            case 4:
                d42Var.v3 = false;
                d42Var.i1();
                return;
            case 5:
                d42Var.y = null;
                d42Var.H = (byte) 0;
                d42Var.d();
                return;
            case 6:
                d42 d42Var2 = this.b;
                vz1 vz1Var = d42Var2.p1;
                if (vz1Var != null) {
                    j = vz1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                f32 f32Var = d42Var2.U1;
                d42Var2.Z1 = j2;
                f32Var.setEffect(j2);
                r32 r32Var2 = d42Var2.K1;
                if (r32Var2 != d42Var2.s1 && r32Var2 != d42Var2.z1) {
                    if (!r32Var2.W(false, 0, 0, j2, d42Var2.v0())) {
                        d42Var2.dismiss();
                    }
                } else {
                    z2 = d42Var2.R0(false, 0, 0, j2, d42Var2.v0());
                }
                vz1 vz1Var2 = d42Var2.p1;
                if (vz1Var2 != null) {
                    vz1Var2.f(!z2);
                    d42Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                d42Var.C2 = null;
                r32 r32Var3 = d42Var.K1;
                if (r32Var3 != d42Var.s1 && (r32Var = d42Var.L1) != (y82Var = d42Var.z1) && r32Var3 != r32Var && r32Var3 != y82Var) {
                    d42Var.d.removeView(r32Var3);
                }
                d42Var.K1.setVisibility(8);
                d42Var.K1.B();
                d42Var.L1.U();
                r32 r32Var4 = d42Var.L1;
                d42Var.K1 = r32Var4;
                d42Var.L1 = null;
                int[] iArr = d42Var.i3.b;
                iArr[0] = iArr[1];
                if (d42Var.D3 == null && d42Var.C3 != d42.j1(r32Var4)) {
                    d42Var.A(d42Var.K1);
                }
                d42Var.M0();
                d42Var.p1(d42Var.K1);
                d42Var.T0(d42Var.k1, false);
                d42Var.D(true);
                d42Var.U();
                d42Var.b4 = Integer.MAX_VALUE;
                d42Var.q1(d42Var.K1, 0);
                return;
            default:
                d42Var.V(true);
                e eVar = d42Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
