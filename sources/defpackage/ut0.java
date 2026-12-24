package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ut0 implements Runnable {
    public final byte a;
    public final a52 b;

    public ut0(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override
    public final void run() {
        g14 g14Var;
        long j;
        o42 o42Var;
        v92 v92Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.hide();
                return;
            case 1:
                if (a52Var.k1) {
                    g14Var = a52Var.b2;
                } else {
                    g14Var = a52Var.Q1;
                }
                if (g14Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(g14Var.getText().toString().trim())) {
                    z = false;
                }
                a52Var.Z0(z);
                return;
            case 2:
                a52Var.s1(false);
                return;
            case 3:
                a52Var.s1(true);
                return;
            case 4:
                a52Var.v3 = false;
                a52Var.i1();
                return;
            case 5:
                a52Var.y = null;
                a52Var.H = (byte) 0;
                a52Var.d();
                return;
            case 6:
                a52 a52Var2 = this.b;
                t02 t02Var = a52Var2.p1;
                if (t02Var != null) {
                    j = t02Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                c42 c42Var = a52Var2.U1;
                a52Var2.Z1 = j2;
                c42Var.setEffect(j2);
                o42 o42Var2 = a52Var2.K1;
                if (o42Var2 != a52Var2.s1 && o42Var2 != a52Var2.z1) {
                    if (!o42Var2.W(false, 0, 0, j2, a52Var2.w0())) {
                        a52Var2.dismiss();
                    }
                } else {
                    z2 = a52Var2.R0(false, 0, 0, j2, a52Var2.w0());
                }
                t02 t02Var2 = a52Var2.p1;
                if (t02Var2 != null) {
                    t02Var2.f(!z2);
                    a52Var2.p1 = null;
                    return;
                }
                return;
            case 7:
                a52Var.C2 = null;
                o42 o42Var3 = a52Var.K1;
                if (o42Var3 != a52Var.s1 && (o42Var = a52Var.L1) != (v92Var = a52Var.z1) && o42Var3 != o42Var && o42Var3 != v92Var) {
                    a52Var.d.removeView(o42Var3);
                }
                a52Var.K1.setVisibility(8);
                a52Var.K1.C();
                a52Var.L1.U();
                o42 o42Var4 = a52Var.L1;
                a52Var.K1 = o42Var4;
                a52Var.L1 = null;
                int[] iArr = a52Var.i3.b;
                iArr[0] = iArr[1];
                if (a52Var.D3 == null && a52Var.C3 != a52.j1(o42Var4)) {
                    a52Var.B(a52Var.K1);
                }
                a52Var.M0();
                a52Var.p1(a52Var.K1);
                a52Var.T0(a52Var.k1, false);
                a52Var.E(true);
                a52Var.U();
                a52Var.b4 = Integer.MAX_VALUE;
                a52Var.q1(a52Var.K1, 0);
                return;
            default:
                a52Var.V(true);
                e eVar = a52Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
