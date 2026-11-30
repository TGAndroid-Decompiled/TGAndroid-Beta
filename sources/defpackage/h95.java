package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class h95 extends od5 {
    public final lb5 R0;

    public h95(lb5 lb5Var, LaunchActivity launchActivity, ua5 ua5Var, d95 d95Var, ArrayList arrayList, ed2 ed2Var, lb5 lb5Var2) {
        super(launchActivity, ua5Var, d95Var, arrayList, ed2Var, lb5Var2);
        this.R0 = lb5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.O4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(boolean z) {
        lb5 lb5Var = this.R0;
        fa5 fa5Var = lb5Var.H1;
        ua5 ua5Var = lb5Var.J1;
        rb5 rb5Var = lb5Var.h4;
        h95 h95Var = lb5Var.T3;
        d95 d95Var = lb5Var.e4;
        lb5Var.l2 = z;
        int i = 0;
        if (lb5.v5) {
            if (!z && h95Var.b) {
                lb5Var.g4.H(lb5Var.f4, false, true);
                return;
            }
            return;
        }
        if (z) {
            lb5Var.c2[0].d(1, false);
            h95Var.L0[0].d(2, false);
            if (!h95Var.b) {
                ua5Var.setVisibility(0);
                fa5Var.setVisibility(0);
            }
            lb5Var.M1(true, false);
            lb5Var.o1.requestLayout();
            if (d95Var.getVisibility() != 0) {
                d95Var.setVisibility(0);
                rb5Var.F(d95Var, true);
                rb5Var.G(d95Var, false);
            } else {
                rb5Var.F(d95Var, true);
                lb5Var.E0(true);
            }
        } else {
            if (!h95Var.b) {
                d95Var.setVisibility(8);
                rb5Var.F(d95Var, false);
            } else {
                fa5Var.setVisibility(8);
                ua5Var.setVisibility(8);
            }
            if (d95Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < d95Var.getChildCount(); i2++) {
                    View childAt = d95Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((qb5) childAt).setProgressToFullscreen(h95Var.c);
                }
            }
        }
        View view = lb5Var.A4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!lb5Var.l2) {
            lb5Var.E0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        lb5 lb5Var = this.R0;
        float f2 = lb5Var.N3;
        h95 h95Var = lb5Var.T3;
        if (h95Var == null) {
            f = 0.0f;
        } else {
            f = h95Var.c;
        }
        lb5Var.H0 = hl.S0(Math.max(f2, f), 1.0f, xrb.w0(null, xrb.ah, false), xrb.w0(null, xrb.Xg, false));
        lb5Var.b.invalidate();
        lb5Var.v1(lb5Var.N3);
    }
}
