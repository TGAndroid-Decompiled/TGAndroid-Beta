package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class is0 implements Runnable {
    public final byte a;
    public final s12 b;

    public is0(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void run() {
        jw3 jw3Var;
        long j;
        g12 g12Var;
        k62 k62Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.hide();
                return;
            case 1:
                if (s12Var.k1) {
                    jw3Var = s12Var.b2;
                } else {
                    jw3Var = s12Var.Q1;
                }
                if (jw3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(jw3Var.getText().toString().trim())) {
                    z = false;
                }
                s12Var.Z0(z);
                return;
            case 2:
                s12Var.s1(false);
                return;
            case 3:
                s12Var.s1(true);
                return;
            case 4:
                s12Var.v3 = false;
                s12Var.i1();
                return;
            case 5:
                s12Var.y = null;
                s12Var.H = (byte) 0;
                s12Var.d();
                return;
            case 6:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.p1;
                if (rx1Var != null) {
                    j = rx1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                w02 w02Var = s12Var2.U1;
                s12Var2.Z1 = j2;
                w02Var.setEffect(j2);
                g12 g12Var2 = s12Var2.K1;
                if (g12Var2 != s12Var2.s1 && g12Var2 != s12Var2.z1) {
                    if (!g12Var2.W(false, 0, 0, j2, s12Var2.v0())) {
                        s12Var2.dismiss();
                    }
                } else {
                    z2 = s12Var2.R0(false, 0, 0, j2, s12Var2.v0());
                }
                rx1 rx1Var2 = s12Var2.p1;
                if (rx1Var2 != null) {
                    rx1Var2.f(!z2);
                    s12Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                s12Var.C2 = null;
                g12 g12Var3 = s12Var.K1;
                if (g12Var3 != s12Var.s1 && (g12Var = s12Var.L1) != (k62Var = s12Var.z1) && g12Var3 != g12Var && g12Var3 != k62Var) {
                    s12Var.d.removeView(g12Var3);
                }
                s12Var.K1.setVisibility(8);
                s12Var.K1.B();
                s12Var.L1.U();
                g12 g12Var4 = s12Var.L1;
                s12Var.K1 = g12Var4;
                s12Var.L1 = null;
                int[] iArr = s12Var.i3.b;
                iArr[0] = iArr[1];
                if (s12Var.D3 == null && s12Var.C3 != s12.j1(g12Var4)) {
                    s12Var.A(s12Var.K1);
                }
                s12Var.M0();
                s12Var.p1(s12Var.K1);
                s12Var.T0(s12Var.k1, false);
                s12Var.D(true);
                s12Var.U();
                s12Var.b4 = Integer.MAX_VALUE;
                s12Var.q1(s12Var.K1, 0);
                return;
            default:
                s12Var.V(true);
                e eVar = s12Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
