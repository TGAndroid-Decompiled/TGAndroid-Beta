package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ea5 extends me5 {
    public final jc5 R0;

    public ea5(jc5 jc5Var, LaunchActivity launchActivity, rb5 rb5Var, aa5 aa5Var, ArrayList arrayList, yd2 yd2Var, jc5 jc5Var2) {
        super(launchActivity, rb5Var, aa5Var, arrayList, yd2Var, jc5Var2);
        this.R0 = jc5Var;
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
        jc5 jc5Var = this.R0;
        cb5 cb5Var = jc5Var.D1;
        rb5 rb5Var = jc5Var.F1;
        pc5 pc5Var = jc5Var.d4;
        ea5 ea5Var = jc5Var.P3;
        aa5 aa5Var = jc5Var.a4;
        jc5Var.h2 = z;
        int i = 0;
        if (jc5.r5) {
            if (!z && ea5Var.b) {
                jc5Var.c4.H(jc5Var.b4, false, true);
                return;
            }
            return;
        }
        if (z) {
            jc5Var.Y1[0].d(1, false);
            ea5Var.L0[0].d(2, false);
            if (!ea5Var.b) {
                rb5Var.setVisibility(0);
                cb5Var.setVisibility(0);
            }
            jc5Var.G1(true, false);
            jc5Var.k1.requestLayout();
            if (aa5Var.getVisibility() != 0) {
                aa5Var.setVisibility(0);
                pc5Var.F(aa5Var, true);
                pc5Var.G(aa5Var, false);
            } else {
                pc5Var.F(aa5Var, true);
                jc5Var.y0(true);
            }
        } else {
            if (!ea5Var.b) {
                aa5Var.setVisibility(8);
                pc5Var.F(aa5Var, false);
            } else {
                cb5Var.setVisibility(8);
                rb5Var.setVisibility(8);
            }
            if (aa5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < aa5Var.getChildCount(); i2++) {
                    View childAt = aa5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((oc5) childAt).setProgressToFullscreen(ea5Var.c);
                }
            }
        }
        View view = jc5Var.w4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!jc5Var.h2) {
            jc5Var.y0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        jc5 jc5Var = this.R0;
        float f2 = jc5Var.J3;
        ea5 ea5Var = jc5Var.P3;
        if (ea5Var == null) {
            f = 0.0f;
        } else {
            f = ea5Var.c;
        }
        jc5Var.F0 = gl.S0(Math.max(f2, f), 1.0f, zsb.w0(null, zsb.ah, false), zsb.w0(null, zsb.Xg, false));
        jc5Var.b.invalidate();
        jc5Var.p1(jc5Var.J3);
    }
}
