package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class qd5 extends wh5 {
    public final uf5 R0;

    public qd5(uf5 uf5Var, LaunchActivity launchActivity, df5 df5Var, md5 md5Var, ArrayList arrayList, ze2 ze2Var, uf5 uf5Var2) {
        super(launchActivity, df5Var, md5Var, arrayList, ze2Var, uf5Var2);
        this.R0 = uf5Var;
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
        uf5 uf5Var = this.R0;
        oe5 oe5Var = uf5Var.D1;
        df5 df5Var = uf5Var.F1;
        ag5 ag5Var = uf5Var.d4;
        qd5 qd5Var = uf5Var.P3;
        md5 md5Var = uf5Var.a4;
        uf5Var.h2 = z;
        int i = 0;
        if (uf5.r5) {
            if (!z && qd5Var.b) {
                uf5Var.c4.H(uf5Var.b4, false, true);
                return;
            }
            return;
        }
        if (z) {
            uf5Var.Y1[0].d(1, false);
            qd5Var.L0[0].d(2, false);
            if (!qd5Var.b) {
                df5Var.setVisibility(0);
                oe5Var.setVisibility(0);
            }
            uf5Var.G1(true, false);
            uf5Var.k1.requestLayout();
            if (md5Var.getVisibility() != 0) {
                md5Var.setVisibility(0);
                ag5Var.F(md5Var, true);
                ag5Var.G(md5Var, false);
            } else {
                ag5Var.F(md5Var, true);
                uf5Var.y0(true);
            }
        } else {
            if (!qd5Var.b) {
                md5Var.setVisibility(8);
                ag5Var.F(md5Var, false);
            } else {
                oe5Var.setVisibility(8);
                df5Var.setVisibility(8);
            }
            if (md5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < md5Var.getChildCount(); i2++) {
                    View childAt = md5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((zf5) childAt).setProgressToFullscreen(qd5Var.c);
                }
            }
        }
        View view = uf5Var.w4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!uf5Var.h2) {
            uf5Var.y0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        uf5 uf5Var = this.R0;
        float f2 = uf5Var.J3;
        qd5 qd5Var = uf5Var.P3;
        if (qd5Var == null) {
            f = 0.0f;
        } else {
            f = qd5Var.c;
        }
        uf5Var.F0 = bm.T0(Math.max(f2, f), 1.0f, cyb.v0(null, cyb.Sg, false), cyb.v0(null, cyb.Pg, false));
        uf5Var.b.invalidate();
        uf5Var.p1(uf5Var.J3);
    }
}
