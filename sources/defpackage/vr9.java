package defpackage;

import android.view.View;
public final class vr9 extends v3i {
    public final ds9 a;
    public final fs9 b;

    public vr9(fs9 fs9Var, ds9 ds9Var) {
        this.b = fs9Var;
        this.a = ds9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.w();
        fs9 fs9Var = this.b;
        if (z) {
            tr9 tr9Var = fs9Var.y3;
            fs9Var.A3 = tr9Var.B0;
            fs9Var.B3 = tr9Var.C0;
            fs9Var.C3 = tr9Var.D0;
            fs9Var.setEditTextsLocked(true);
            fs9Var.s3();
            fs9Var.a3();
            return;
        }
        final int i = fs9Var.A3;
        final int i2 = fs9Var.B3;
        final int i3 = fs9Var.C3;
        fs9Var.A3 = -1;
        fs9Var.B3 = -1;
        fs9Var.C3 = 0;
        boolean z2 = fs9Var.D3;
        final float f = fs9Var.E3;
        final float f2 = fs9Var.F3;
        fs9Var.D3 = false;
        fs9Var.setEditTextsLocked(false);
        fs9Var.a3();
        if (z2) {
            fs9Var.post(new Runnable() {
                @Override
                public final void run() {
                    fs9 fs9Var2 = vr9.this.b;
                    for (int i4 = 0; i4 < fs9Var2.getChildCount(); i4++) {
                        View childAt = fs9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof bw9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            bw9 bw9Var = (bw9) childAt;
                            if (!fs9.q4(bw9Var.getEditText(), f3, f4)) {
                                if (bw9Var.l() && fs9.q4(bw9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof dp9) {
                            if (fs9.q4(((dp9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof kp9) && fs9.q4(((kp9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        fs9Var2.H4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            fs9Var.post(new cn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = fs9Var.findFocus();
            if (findFocus instanceof wp9) {
                fs9Var.post(new rp9((wp9) findFocus, (byte) 2));
            }
        }
    }
}
