package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class vq0 implements Runnable {
    public final byte a;
    public final s12 b;

    public vq0(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void run() {
        vu3 vu3Var;
        long j;
        k12 k12Var;
        j62 j62Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.hide();
                return;
            case 1:
                if (s12Var.W1) {
                    vu3Var = s12Var.M2;
                } else {
                    vu3Var = s12Var.B2;
                }
                if (vu3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(vu3Var.getText().toString().trim())) {
                    z = false;
                }
                s12Var.x1(z);
                return;
            case 2:
                s12Var.A0 = null;
                s12Var.B0 = (byte) 0;
                s12Var.H();
                return;
            case 3:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.b2;
                if (rx1Var != null) {
                    j = rx1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                z02 z02Var = s12Var2.F2;
                s12Var2.K2 = j2;
                z02Var.setEffect(j2);
                k12 k12Var2 = s12Var2.v2;
                if (k12Var2 != s12Var2.d2 && k12Var2 != s12Var2.k2) {
                    if (!k12Var2.L(false, 0, 0, j2, s12Var2.b1())) {
                        s12Var2.dismiss();
                    }
                } else {
                    z2 = s12Var2.q1(false, 0, 0, j2, s12Var2.b1());
                }
                rx1 rx1Var2 = s12Var2.b2;
                if (rx1Var2 != null) {
                    rx1Var2.f(!z2);
                    s12Var2.b2 = null;
                    return;
                }
                return;
            case 4:
                s12Var.p1();
                return;
            case 5:
                s12Var.a(true);
                e eVar = s12Var.Z1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            default:
                s12Var.q3 = null;
                k12 k12Var3 = s12Var.v2;
                if (k12Var3 != s12Var.d2 && (k12Var = s12Var.w2) != (j62Var = s12Var.k2) && k12Var3 != k12Var && k12Var3 != j62Var) {
                    s12Var.b.removeView(k12Var3);
                }
                s12Var.v2.setVisibility(8);
                s12Var.v2.t();
                s12Var.w2.I();
                s12Var.v2 = s12Var.w2;
                s12Var.w2 = null;
                int[] iArr = s12Var.Y3;
                iArr[0] = iArr[1];
                s12Var.r1(s12Var.W1, false);
                s12Var.H1();
                return;
        }
    }
}
