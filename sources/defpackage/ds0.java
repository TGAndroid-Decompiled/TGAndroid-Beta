package defpackage;

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ds0 implements Runnable {
    public final byte a;
    public final f32 b;

    public ds0(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void run() {
        xw3 xw3Var;
        long j;
        t22 t22Var;
        y72 y72Var;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.hide();
                return;
            case 1:
                if (f32Var.h1) {
                    xw3Var = f32Var.Y1;
                } else {
                    xw3Var = f32Var.N1;
                }
                if (xw3Var.getEditText().getLineCount() <= 2 || TextUtils.isEmpty(xw3Var.getText().toString().trim())) {
                    z = false;
                }
                f32Var.Z0(z);
                return;
            case 2:
                f32Var.s1(false);
                return;
            case 3:
                f32Var.s1(true);
                return;
            case 4:
                f32Var.s3 = false;
                f32Var.i1();
                return;
            case 5:
                f32Var.y = null;
                f32Var.E = (byte) 0;
                f32Var.d();
                return;
            case 6:
                f32 f32Var2 = this.b;
                az1 az1Var = f32Var2.m1;
                if (az1Var != null) {
                    j = az1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                h22 h22Var = f32Var2.R1;
                f32Var2.W1 = j2;
                h22Var.setEffect(j2);
                t22 t22Var2 = f32Var2.H1;
                if (t22Var2 != f32Var2.p1 && t22Var2 != f32Var2.w1) {
                    if (!t22Var2.W(false, 0, 0, j2, f32Var2.w0())) {
                        f32Var2.dismiss();
                    }
                } else {
                    z2 = f32Var2.R0(false, 0, 0, j2, f32Var2.w0());
                }
                az1 az1Var2 = f32Var2.m1;
                if (az1Var2 != null) {
                    az1Var2.f(!z2);
                    f32Var2.m1 = null;
                    return;
                }
                return;
            case 7:
                f32Var.z2 = null;
                t22 t22Var3 = f32Var.H1;
                if (t22Var3 != f32Var.p1 && (t22Var = f32Var.I1) != (y72Var = f32Var.w1) && t22Var3 != t22Var && t22Var3 != y72Var) {
                    f32Var.d.removeView(t22Var3);
                }
                f32Var.H1.setVisibility(8);
                f32Var.H1.B();
                f32Var.I1.U();
                t22 t22Var4 = f32Var.I1;
                f32Var.H1 = t22Var4;
                f32Var.I1 = null;
                int[] iArr = f32Var.f3.b;
                iArr[0] = iArr[1];
                if (f32Var.A3 == null && f32Var.z3 != f32.j1(t22Var4)) {
                    f32Var.B(f32Var.H1);
                }
                f32Var.M0();
                f32Var.p1(f32Var.H1);
                f32Var.T0(f32Var.h1, false);
                f32Var.F(true);
                f32Var.V();
                f32Var.Y3 = Integer.MAX_VALUE;
                f32Var.q1(f32Var.H1, 0);
                return;
            default:
                f32Var.W(true);
                e eVar = f32Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
        }
    }
}
