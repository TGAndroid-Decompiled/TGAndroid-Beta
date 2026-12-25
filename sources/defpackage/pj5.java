package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class pj5 extends vn5 {
    public final ul5 U0;

    public pj5(ul5 ul5Var, LaunchActivity launchActivity, dl5 dl5Var, lj5 lj5Var, ArrayList arrayList, dh2 dh2Var, ul5 ul5Var2) {
        super(launchActivity, dl5Var, lj5Var, arrayList, dh2Var, ul5Var2);
        this.U0 = ul5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(boolean z) {
        ul5 ul5Var = this.U0;
        nk5 nk5Var = ul5Var.G1;
        dl5 dl5Var = ul5Var.I1;
        am5 am5Var = ul5Var.g4;
        pj5 pj5Var = ul5Var.S3;
        lj5 lj5Var = ul5Var.d4;
        ul5Var.k2 = z;
        int i = 0;
        if (ul5.u5) {
            if (!z && pj5Var.b) {
                ul5Var.f4.H(ul5Var.e4, false, true);
                return;
            }
            return;
        }
        if (z) {
            ul5Var.b2[0].d(1, false);
            pj5Var.O0[0].d(2, false);
            if (!pj5Var.b) {
                dl5Var.setVisibility(0);
                nk5Var.setVisibility(0);
            }
            ul5Var.H1(true, false);
            ul5Var.n1.requestLayout();
            if (lj5Var.getVisibility() != 0) {
                lj5Var.setVisibility(0);
                am5Var.F(lj5Var, true);
                am5Var.G(lj5Var, false);
            } else {
                am5Var.F(lj5Var, true);
                ul5Var.z0(true);
            }
        } else {
            if (!pj5Var.b) {
                lj5Var.setVisibility(8);
                am5Var.F(lj5Var, false);
            } else {
                nk5Var.setVisibility(8);
                dl5Var.setVisibility(8);
            }
            if (lj5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < lj5Var.getChildCount(); i2++) {
                    View childAt = lj5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((zl5) childAt).setProgressToFullscreen(pj5Var.c);
                }
            }
        }
        View view = ul5Var.z4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!ul5Var.k2) {
            ul5Var.z0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        ul5 ul5Var = this.U0;
        float f2 = ul5Var.M3;
        pj5 pj5Var = ul5Var.S3;
        if (pj5Var == null) {
            f = 0.0f;
        } else {
            f = pj5Var.c;
        }
        ul5Var.I0 = cn.U0(Math.max(f2, f), 1.0f, d7c.v0(null, d7c.Sg, false), d7c.v0(null, d7c.Pg, false));
        ul5Var.b.invalidate();
        ul5Var.q1(ul5Var.M3);
    }
}
