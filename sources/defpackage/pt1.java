package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class pt1 extends hb {
    public final qt1 x;

    public pt1(qt1 qt1Var, qt1 qt1Var2) {
        super(qt1Var2);
        this.x = qt1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        cv1 cv1Var = this.x.D0;
        zm5 parentLayout = cv1Var.getParentLayout();
        if (!cv1Var.ob) {
            z = ((e) cv1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) cv1Var).inBubbleMode;
                if (!z2 && !hl.E && parentLayout != null && cv1Var.Oa <= 0 && System.currentTimeMillis() - cv1Var.da >= 250) {
                    if ((cv1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) cv1Var).isPaused;
                        if (!z3 && cv1Var.f6) {
                            g41 g41Var = cv1Var.Y1;
                            if (g41Var == null || !g41Var.isShowing()) {
                                pr1 pr1Var = cv1Var.a0;
                                if (pr1Var == null || pr1Var.getTrendingStickersAlert() == null || !cv1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        ni5 ni5Var;
        qt1 qt1Var = this.x;
        cv1 cv1Var = qt1Var.D0;
        if (cv1Var.getParentLayout() == null || !((ActionBarLayout) cv1Var.getParentLayout()).n) {
            cv1Var.V9 = f;
            cv1Var.W9 = f2;
            g41 g41Var = cv1Var.Y1;
            if (g41Var == null || !g41Var.isShowing()) {
                aVar = ((e) cv1Var).actionBar;
                aVar.setTranslationY(f);
                is1 is1Var = cv1Var.Qb;
                if (is1Var != null) {
                    float f3 = cv1Var.V9;
                    bs1 bs1Var = cv1Var.D1;
                    if (bs1Var != null) {
                        i = bs1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    is1Var.setTranslationY(f3 + i);
                }
                ni5 ni5Var2 = cv1Var.L1;
                if (ni5Var2 != null) {
                    ni5Var2.setTranslationY(f);
                }
                ni5 ni5Var3 = cv1Var.K1;
                if (ni5Var3 != null) {
                    ni5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = cv1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                cv1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                cv1Var.m1.setBackgroundTranslation(i2);
                r rVar = cv1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                b81 b81Var = cv1Var.N2;
                if (b81Var != null) {
                    wk0 wk0Var = (wk0) b81Var.b;
                    wk0Var.u = f;
                    wk0Var.d.invalidate();
                }
                cv1Var.setFragmentPanTranslationOffset(i2);
                cv1Var.M7();
                cv1Var.O7();
            } else {
                qt1Var.setNonNoveTranslation(f);
            }
            cv1Var.A0.invalidate();
            w21 w21Var = w21.x;
            if (w21Var != null && cv1Var.Wc != null) {
                w21Var.l();
            }
            if (hl.P1() && (cv1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) cv1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof gk3) {
                    gk3 gk3Var = (gk3) lastFragment;
                    gk3Var.x1 = f;
                    gk3Var.t5();
                }
            }
            ni5 ni5Var4 = cv1Var.H2;
            if (ni5Var4 != null && ni5Var4.W) {
                ni5Var4.y(cv1Var.a0.getAudioVideoButtonContainer(), false);
            }
            jr1 jr1Var = cv1Var.m2;
            if (jr1Var != null && (ni5Var = jr1Var.B0) != null) {
                ni5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        pv1 pv1Var;
        cv1 cv1Var = this.x.D0;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null && (pv1Var = pr1Var.v0) != null) {
            pv1Var.run();
            pr1Var.v0 = null;
        }
        ni5 ni5Var = cv1Var.H2;
        if (ni5Var != null && ni5Var.W) {
            ni5Var.y(cv1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(int i, boolean z) {
        iw1 iw1Var;
        cv1 cv1Var = this.x.D0;
        cv1Var.R4 = true;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            if (z && (iw1Var = pr1Var.W) != null) {
                hl.r(iw1Var);
                pr1Var.W.run();
            }
            lj1 lj1Var = pr1Var.a0;
            if (lj1Var != null) {
                hl.r(lj1Var);
                pr1Var.a0.run();
            }
        }
        ni5 ni5Var = cv1Var.u2;
        if (ni5Var != null) {
            ni5Var.f(false);
        }
        ni5 ni5Var2 = cv1Var.P1;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        qt1 qt1Var = this.x;
        cv1 cv1Var = qt1Var.D0;
        if (qt1Var.getKeyboardHeight() <= hl.M(20.0f) && cv1Var.a0.U0()) {
            return cv1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
