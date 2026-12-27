package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class pt0 implements Runnable {
    public final byte a;
    public final t42 b;

    public pt0(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override
    public final void run() {
        b14 b14Var;
        long j;
        h42 h42Var;
        o92 o92Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.hide();
                return;
            case 1:
                if (t42Var.k1) {
                    b14Var = t42Var.b2;
                } else {
                    b14Var = t42Var.Q1;
                }
                if (b14Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(b14Var.getText().toString().trim())) {
                    z = false;
                }
                t42Var.Z0(z);
                return;
            case 2:
                t42Var.s1(false);
                return;
            case 3:
                t42Var.s1(true);
                return;
            case 4:
                t42Var.v3 = false;
                t42Var.i1();
                return;
            case 5:
                t42Var.y = null;
                t42Var.H = (byte) 0;
                t42Var.d();
                return;
            case 6:
                t42 t42Var2 = this.b;
                m02 m02Var = t42Var2.p1;
                if (m02Var != null) {
                    j = m02Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                v32 v32Var = t42Var2.U1;
                t42Var2.Z1 = j2;
                v32Var.setEffect(j2);
                h42 h42Var2 = t42Var2.K1;
                if (h42Var2 != t42Var2.s1 && h42Var2 != t42Var2.z1) {
                    if (!h42Var2.W(false, 0, 0, j2, t42Var2.w0())) {
                        t42Var2.dismiss();
                    }
                } else {
                    z2 = t42Var2.R0(false, 0, 0, j2, t42Var2.w0());
                }
                m02 m02Var2 = t42Var2.p1;
                if (m02Var2 != null) {
                    m02Var2.f(!z2);
                    t42Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                t42Var.C2 = null;
                h42 h42Var3 = t42Var.K1;
                if (h42Var3 != t42Var.s1 && (h42Var = t42Var.L1) != (o92Var = t42Var.z1) && h42Var3 != h42Var && h42Var3 != o92Var) {
                    t42Var.d.removeView(h42Var3);
                }
                t42Var.K1.setVisibility(8);
                t42Var.K1.B();
                t42Var.L1.U();
                h42 h42Var4 = t42Var.L1;
                t42Var.K1 = h42Var4;
                t42Var.L1 = null;
                int[] iArr = t42Var.i3.b;
                iArr[0] = iArr[1];
                if (t42Var.D3 == null && t42Var.C3 != t42.j1(h42Var4)) {
                    t42Var.A(t42Var.K1);
                }
                t42Var.M0();
                t42Var.p1(t42Var.K1);
                t42Var.T0(t42Var.k1, false);
                t42Var.D(true);
                t42Var.U();
                t42Var.b4 = Integer.MAX_VALUE;
                t42Var.q1(t42Var.K1, 0);
                return;
            default:
                t42Var.V(true);
                e eVar = t42Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
