package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class d85 extends kc5 {
    public final ha5 R0;

    public d85(ha5 ha5Var, LaunchActivity launchActivity, q95 q95Var, z75 z75Var, ArrayList arrayList, dd2 dd2Var, ha5 ha5Var2) {
        super(launchActivity, q95Var, z75Var, arrayList, dd2Var, ha5Var2);
        this.R0 = ha5Var;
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
        ha5 ha5Var = this.R0;
        b95 b95Var = ha5Var.H1;
        q95 q95Var = ha5Var.J1;
        na5 na5Var = ha5Var.h4;
        d85 d85Var = ha5Var.T3;
        z75 z75Var = ha5Var.e4;
        ha5Var.l2 = z;
        int i = 0;
        if (ha5.v5) {
            if (!z && d85Var.b) {
                ha5Var.g4.H(ha5Var.f4, false, true);
                return;
            }
            return;
        }
        if (z) {
            ha5Var.c2[0].d(1, false);
            d85Var.L0[0].d(2, false);
            if (!d85Var.b) {
                q95Var.setVisibility(0);
                b95Var.setVisibility(0);
            }
            ha5Var.M1(true, false);
            ha5Var.o1.requestLayout();
            if (z75Var.getVisibility() != 0) {
                z75Var.setVisibility(0);
                na5Var.F(z75Var, true);
                na5Var.G(z75Var, false);
            } else {
                na5Var.F(z75Var, true);
                ha5Var.E0(true);
            }
        } else {
            if (!d85Var.b) {
                z75Var.setVisibility(8);
                na5Var.F(z75Var, false);
            } else {
                b95Var.setVisibility(8);
                q95Var.setVisibility(8);
            }
            if (z75Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < z75Var.getChildCount(); i2++) {
                    View childAt = z75Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((ma5) childAt).setProgressToFullscreen(d85Var.c);
                }
            }
        }
        View view = ha5Var.A4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!ha5Var.l2) {
            ha5Var.E0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        ha5 ha5Var = this.R0;
        float f2 = ha5Var.N3;
        d85 d85Var = ha5Var.T3;
        if (d85Var == null) {
            f = 0.0f;
        } else {
            f = d85Var.c;
        }
        ha5Var.H0 = gl.S0(Math.max(f2, f), 1.0f, pqb.w0(null, pqb.ah, false), pqb.w0(null, pqb.Xg, false));
        ha5Var.b.invalidate();
        ha5Var.v1(ha5Var.N3);
    }
}
