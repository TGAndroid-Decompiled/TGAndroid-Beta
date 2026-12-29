package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
public final class pu1 extends ib {
    public final qu1 x;

    public pu1(qu1 qu1Var, qu1 qu1Var2) {
        super(qu1Var2);
        this.x = qu1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        yv1 yv1Var = this.x.s0;
        lr5 parentLayout = yv1Var.getParentLayout();
        if (!yv1Var.yb) {
            z = ((e) yv1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) yv1Var).inBubbleMode;
                if (!z2 && !nm.E && parentLayout != null && yv1Var.Ya <= 0 && System.currentTimeMillis() - yv1Var.na >= 250) {
                    if ((yv1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) yv1Var).isPaused;
                        if (!z3 && yv1Var.k6) {
                            x51 x51Var = yv1Var.c2;
                            if (x51Var == null || !x51Var.isShowing()) {
                                ts1 ts1Var = yv1Var.e0;
                                if (ts1Var == null || ts1Var.getTrendingStickersAlert() == null || !yv1Var.e0.getTrendingStickersAlert().isShowing()) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        a aVar;
        int i;
        an5 an5Var;
        qu1 qu1Var = this.x;
        yv1 yv1Var = qu1Var.s0;
        if (yv1Var.getParentLayout() == null || !((ActionBarLayout) yv1Var.getParentLayout()).n) {
            yv1Var.ca = f;
            x51 x51Var = yv1Var.c2;
            if (x51Var == null || !x51Var.isShowing()) {
                aVar = ((e) yv1Var).actionBar;
                aVar.setTranslationY(f);
                kt1 kt1Var = yv1Var.fc;
                if (kt1Var != null) {
                    float f3 = yv1Var.ca;
                    dt1 dt1Var = yv1Var.H1;
                    if (dt1Var != null) {
                        i = dt1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    kt1Var.setTranslationY(f3 + i);
                }
                an5 an5Var2 = yv1Var.P1;
                if (an5Var2 != null) {
                    an5Var2.setTranslationY(f);
                }
                an5 an5Var3 = yv1Var.O1;
                if (an5Var3 != null) {
                    an5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = yv1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                yv1Var.V.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                yv1Var.q1.setBackgroundTranslation(i2);
                s sVar = yv1Var.u3;
                if (sVar != null) {
                    sVar.B0 = 0.5f * f;
                    sVar.f0();
                }
                u91 u91Var = yv1Var.R2;
                if (u91Var != null) {
                    xm0 xm0Var = (xm0) u91Var.b;
                    xm0Var.u = f;
                    xm0Var.d.invalidate();
                }
                yv1Var.setFragmentPanTranslationOffset(i2);
                yv1Var.W7();
                yv1Var.Y7();
            } else {
                qu1Var.setNonNoveTranslation(f);
            }
            yv1Var.E0.invalidate();
            o41 o41Var = o41.x;
            if (o41Var != null && yv1Var.nd != null) {
                o41Var.l();
            }
            if (nm.S1() && (yv1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) yv1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof an3) {
                    an3 an3Var = (an3) lastFragment;
                    an3Var.A1 = f;
                    an3Var.C5();
                }
            }
            an5 an5Var4 = yv1Var.L2;
            if (an5Var4 != null && an5Var4.c0) {
                an5Var4.A(yv1Var.e0.getAudioVideoButtonContainer(), false);
            }
            ns1 ns1Var = yv1Var.q2;
            if (ns1Var != null && (an5Var = ns1Var.E0) != null) {
                an5Var.B();
            }
        }
    }

    @Override
    public final void f() {
        lw1 lw1Var;
        yv1 yv1Var = this.x.s0;
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null && (lw1Var = ts1Var.y0) != null) {
            lw1Var.run();
            ts1Var.y0 = null;
        }
        an5 an5Var = yv1Var.L2;
        if (an5Var != null && an5Var.c0) {
            an5Var.A(yv1Var.e0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        hx1 hx1Var;
        yv1 yv1Var = this.x.s0;
        yv1Var.W4 = true;
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null) {
            if (z && (hx1Var = ts1Var.c0) != null) {
                nm.r(hx1Var);
                ts1Var.c0.run();
            }
            oj1 oj1Var = ts1Var.d0;
            if (oj1Var != null) {
                nm.r(oj1Var);
                ts1Var.d0.run();
            }
        }
        an5 an5Var = yv1Var.y2;
        if (an5Var != null) {
            an5Var.f(false);
        }
        an5 an5Var2 = yv1Var.T1;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        qu1 qu1Var = this.x;
        yv1 yv1Var = qu1Var.s0;
        if (qu1Var.getKeyboardHeight() <= nm.M(20.0f) && yv1Var.e0.Z0()) {
            return yv1Var.e0.getEmojiPadding();
        }
        return 0;
    }
}
