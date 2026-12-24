package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class tj5 extends zn5 {
    public final yl5 U0;

    public tj5(yl5 yl5Var, LaunchActivity launchActivity, hl5 hl5Var, pj5 pj5Var, ArrayList arrayList, fh2 fh2Var, yl5 yl5Var2) {
        super(launchActivity, hl5Var, pj5Var, arrayList, fh2Var, yl5Var2);
        this.U0 = yl5Var;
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
        yl5 yl5Var = this.U0;
        rk5 rk5Var = yl5Var.G1;
        hl5 hl5Var = yl5Var.I1;
        em5 em5Var = yl5Var.g4;
        tj5 tj5Var = yl5Var.S3;
        pj5 pj5Var = yl5Var.d4;
        yl5Var.k2 = z;
        int i = 0;
        if (yl5.u5) {
            if (!z && tj5Var.b) {
                yl5Var.f4.H(yl5Var.e4, false, true);
                return;
            }
            return;
        }
        if (z) {
            yl5Var.b2[0].d(1, false);
            tj5Var.O0[0].d(2, false);
            if (!tj5Var.b) {
                hl5Var.setVisibility(0);
                rk5Var.setVisibility(0);
            }
            yl5Var.H1(true, false);
            yl5Var.n1.requestLayout();
            if (pj5Var.getVisibility() != 0) {
                pj5Var.setVisibility(0);
                em5Var.F(pj5Var, true);
                em5Var.G(pj5Var, false);
            } else {
                em5Var.F(pj5Var, true);
                yl5Var.z0(true);
            }
        } else {
            if (!tj5Var.b) {
                pj5Var.setVisibility(8);
                em5Var.F(pj5Var, false);
            } else {
                rk5Var.setVisibility(8);
                hl5Var.setVisibility(8);
            }
            if (pj5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < pj5Var.getChildCount(); i2++) {
                    View childAt = pj5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((dm5) childAt).setProgressToFullscreen(tj5Var.c);
                }
            }
        }
        View view = yl5Var.z4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!yl5Var.k2) {
            yl5Var.z0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        yl5 yl5Var = this.U0;
        float f2 = yl5Var.M3;
        tj5 tj5Var = yl5Var.S3;
        if (tj5Var == null) {
            f = 0.0f;
        } else {
            f = tj5Var.c;
        }
        yl5Var.I0 = cn.U0(Math.max(f2, f), 1.0f, l8c.v0(null, l8c.Sg, false), l8c.v0(null, l8c.Pg, false));
        yl5Var.b.invalidate();
        yl5Var.q1(yl5Var.M3);
    }
}
