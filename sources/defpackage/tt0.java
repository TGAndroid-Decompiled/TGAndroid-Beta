package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class tt0 implements Runnable {
    public final byte a;
    public final y42 b;

    public tt0(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override
    public final void run() {
        e14 e14Var;
        long j;
        m42 m42Var;
        t92 t92Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                y42Var.hide();
                return;
            case 1:
                if (y42Var.k1) {
                    e14Var = y42Var.b2;
                } else {
                    e14Var = y42Var.Q1;
                }
                if (e14Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(e14Var.getText().toString().trim())) {
                    z = false;
                }
                y42Var.Z0(z);
                return;
            case 2:
                y42Var.s1(false);
                return;
            case 3:
                y42Var.s1(true);
                return;
            case 4:
                y42Var.v3 = false;
                y42Var.i1();
                return;
            case 5:
                y42Var.y = null;
                y42Var.H = (byte) 0;
                y42Var.d();
                return;
            case 6:
                y42 y42Var2 = this.b;
                r02 r02Var = y42Var2.p1;
                if (r02Var != null) {
                    j = r02Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                a42 a42Var = y42Var2.U1;
                y42Var2.Z1 = j2;
                a42Var.setEffect(j2);
                m42 m42Var2 = y42Var2.K1;
                if (m42Var2 != y42Var2.s1 && m42Var2 != y42Var2.z1) {
                    if (!m42Var2.W(false, 0, 0, j2, y42Var2.w0())) {
                        y42Var2.dismiss();
                    }
                } else {
                    z2 = y42Var2.R0(false, 0, 0, j2, y42Var2.w0());
                }
                r02 r02Var2 = y42Var2.p1;
                if (r02Var2 != null) {
                    r02Var2.f(!z2);
                    y42Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                y42Var.C2 = null;
                m42 m42Var3 = y42Var.K1;
                if (m42Var3 != y42Var.s1 && (m42Var = y42Var.L1) != (t92Var = y42Var.z1) && m42Var3 != m42Var && m42Var3 != t92Var) {
                    y42Var.d.removeView(m42Var3);
                }
                y42Var.K1.setVisibility(8);
                y42Var.K1.C();
                y42Var.L1.U();
                m42 m42Var4 = y42Var.L1;
                y42Var.K1 = m42Var4;
                y42Var.L1 = null;
                int[] iArr = y42Var.i3.b;
                iArr[0] = iArr[1];
                if (y42Var.D3 == null && y42Var.C3 != y42.j1(m42Var4)) {
                    y42Var.B(y42Var.K1);
                }
                y42Var.M0();
                y42Var.p1(y42Var.K1);
                y42Var.T0(y42Var.k1, false);
                y42Var.E(true);
                y42Var.U();
                y42Var.b4 = Integer.MAX_VALUE;
                y42Var.q1(y42Var.K1, 0);
                return;
            default:
                y42Var.V(true);
                e eVar = y42Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
