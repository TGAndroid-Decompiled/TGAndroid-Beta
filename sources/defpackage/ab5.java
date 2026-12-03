package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ab5 extends if5 {
    public final fd5 R0;

    public ab5(fd5 fd5Var, LaunchActivity launchActivity, nc5 nc5Var, wa5 wa5Var, ArrayList arrayList, me2 me2Var, fd5 fd5Var2) {
        super(launchActivity, nc5Var, wa5Var, arrayList, me2Var, fd5Var2);
        this.R0 = fd5Var;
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
        fd5 fd5Var = this.R0;
        yb5 yb5Var = fd5Var.D1;
        nc5 nc5Var = fd5Var.F1;
        ld5 ld5Var = fd5Var.d4;
        ab5 ab5Var = fd5Var.P3;
        wa5 wa5Var = fd5Var.a4;
        fd5Var.h2 = z;
        int i = 0;
        if (fd5.r5) {
            if (!z && ab5Var.b) {
                fd5Var.c4.H(fd5Var.b4, false, true);
                return;
            }
            return;
        }
        if (z) {
            fd5Var.Y1[0].d(1, false);
            ab5Var.L0[0].d(2, false);
            if (!ab5Var.b) {
                nc5Var.setVisibility(0);
                yb5Var.setVisibility(0);
            }
            fd5Var.G1(true, false);
            fd5Var.k1.requestLayout();
            if (wa5Var.getVisibility() != 0) {
                wa5Var.setVisibility(0);
                ld5Var.F(wa5Var, true);
                ld5Var.G(wa5Var, false);
            } else {
                ld5Var.F(wa5Var, true);
                fd5Var.y0(true);
            }
        } else {
            if (!ab5Var.b) {
                wa5Var.setVisibility(8);
                ld5Var.F(wa5Var, false);
            } else {
                yb5Var.setVisibility(8);
                nc5Var.setVisibility(8);
            }
            if (wa5Var.getVisibility() == 0) {
                for (int i2 = 0; i2 < wa5Var.getChildCount(); i2++) {
                    View childAt = wa5Var.getChildAt(i2);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((kd5) childAt).setProgressToFullscreen(ab5Var.c);
                }
            }
        }
        View view = fd5Var.w4;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (!fd5Var.h2) {
            fd5Var.y0(true);
        }
    }

    @Override
    public final void j() {
        float f;
        invalidate();
        fd5 fd5Var = this.R0;
        float f2 = fd5Var.J3;
        ab5 ab5Var = fd5Var.P3;
        if (ab5Var == null) {
            f = 0.0f;
        } else {
            f = ab5Var.c;
        }
        fd5Var.F0 = pl.S0(Math.max(f2, f), 1.0f, wtb.w0(null, wtb.ah, false), wtb.w0(null, wtb.Xg, false));
        fd5Var.b.invalidate();
        fd5Var.p1(fd5Var.J3);
    }
}
