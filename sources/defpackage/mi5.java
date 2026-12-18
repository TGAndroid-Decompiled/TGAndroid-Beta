package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class mi5 extends sm5 {
    public final rk5 U0;

    public mi5(rk5 rk5Var, LaunchActivity launchActivity, zj5 zj5Var, ii5 ii5Var, ArrayList arrayList, bg2 bg2Var, rk5 rk5Var2) {
        super(launchActivity, zj5Var, ii5Var, arrayList, bg2Var, rk5Var2);
        this.U0 = rk5Var;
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
        rk5 rk5Var = this.U0;
        kj5 kj5Var = rk5Var.G1;
        zj5 zj5Var = rk5Var.I1;
        xk5 xk5Var = rk5Var.g4;
        mi5 mi5Var = rk5Var.S3;
        ii5 ii5Var = rk5Var.d4;
        rk5Var.k2 = z;
        int i = 0;
        if (rk5.u5) {
            if (!z && mi5Var.b) {
                rk5Var.f4.H(rk5Var.e4, false, true);
                return;
            }
            return;
        }
        if (z) {
            rk5Var.b2[0].d(1, false);
            mi5Var.O0[0].d(2, false);
            if (!mi5Var.b) {
                zj5Var.setVisibility(0);
                kj5Var.setVisibility(0);
            }
            rk5Var.G1(true, false);
            rk5Var.n1.requestLayout();
            if (ii5Var.getVisibility() != 0) {
                ii5Var.setVisibility(0);
                xk5Var.F(ii5Var, true);
                xk5Var.G(ii5Var, false);
            } else {
                xk5Var.F(ii5Var, true);
                rk5Var.x0(true);
            }
        } else {
            if (!mi5Var.b) {
                ii5Var.setVisibility(8);
                xk5Var.F(ii5Var, false);
            } else {
                kj5Var.setVisibility(8);
                zj5Var.setVisibility(8);
            }
            if (ii5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < ii5Var.getChildCount(); i2++) {
                    View childAt = ii5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((wk5) childAt).setProgressToFullscreen(mi5Var.c);
                }
            }
        }
        View view = rk5Var.z4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!rk5Var.k2) {
            rk5Var.x0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        rk5 rk5Var = this.U0;
        float f2 = rk5Var.M3;
        mi5 mi5Var = rk5Var.S3;
        if (mi5Var == null) {
            f = 0.0f;
        } else {
            f = mi5Var.c;
        }
        rk5Var.I0 = cm.T0(Math.max(f2, f), 1.0f, j6c.v0(null, j6c.Sg, false), j6c.v0(null, j6c.Pg, false));
        rk5Var.b.invalidate();
        rk5Var.p1(rk5Var.M3);
    }
}
