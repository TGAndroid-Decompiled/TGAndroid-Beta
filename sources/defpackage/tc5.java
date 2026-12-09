package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class tc5 extends zg5 {
    public final xe5 R0;

    public tc5(xe5 xe5Var, LaunchActivity launchActivity, ge5 ge5Var, pc5 pc5Var, ArrayList arrayList, ue2 ue2Var, xe5 xe5Var2) {
        super(launchActivity, ge5Var, pc5Var, arrayList, ue2Var, xe5Var2);
        this.R0 = xe5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(boolean z) {
        xe5 xe5Var = this.R0;
        rd5 rd5Var = xe5Var.D1;
        ge5 ge5Var = xe5Var.F1;
        df5 df5Var = xe5Var.d4;
        tc5 tc5Var = xe5Var.P3;
        pc5 pc5Var = xe5Var.a4;
        xe5Var.h2 = z;
        int i = 0;
        if (xe5.r5) {
            if (!z && tc5Var.b) {
                xe5Var.c4.H(xe5Var.b4, false, true);
                return;
            }
            return;
        }
        if (z) {
            xe5Var.Y1[0].d(1, false);
            tc5Var.L0[0].d(2, false);
            if (!tc5Var.b) {
                ge5Var.setVisibility(0);
                rd5Var.setVisibility(0);
            }
            xe5Var.G1(true, false);
            xe5Var.k1.requestLayout();
            if (pc5Var.getVisibility() != 0) {
                pc5Var.setVisibility(0);
                df5Var.F(pc5Var, true);
                df5Var.G(pc5Var, false);
            } else {
                df5Var.F(pc5Var, true);
                xe5Var.y0(true);
            }
        } else {
            if (!tc5Var.b) {
                pc5Var.setVisibility(8);
                df5Var.F(pc5Var, false);
            } else {
                rd5Var.setVisibility(8);
                ge5Var.setVisibility(8);
            }
            if (pc5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < pc5Var.getChildCount(); i2++) {
                    View childAt = pc5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((cf5) childAt).setProgressToFullscreen(tc5Var.c);
                }
            }
        }
        View view = xe5Var.w4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!xe5Var.h2) {
            xe5Var.y0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        xe5 xe5Var = this.R0;
        float f2 = xe5Var.J3;
        tc5 tc5Var = xe5Var.P3;
        if (tc5Var == null) {
            f = 0.0f;
        } else {
            f = tc5Var.c;
        }
        xe5Var.F0 = bm.T0(Math.max(f2, f), 1.0f, nwb.x0(null, nwb.Yg, false), nwb.x0(null, nwb.Vg, false));
        xe5Var.b.invalidate();
        xe5Var.p1(xe5Var.J3);
    }
}
