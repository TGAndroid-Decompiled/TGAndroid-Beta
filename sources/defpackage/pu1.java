package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class pu1 extends hb {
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
        cw1 cw1Var = this.x.H0;
        so5 parentLayout = cw1Var.getParentLayout();
        if (!cw1Var.ob) {
            z = ((e) cw1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) cw1Var).inBubbleMode;
                if (!z2 && !pl.E && parentLayout != null && cw1Var.Oa <= 0 && System.currentTimeMillis() - cw1Var.da >= 250) {
                    if ((cw1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) cw1Var).isPaused;
                        if (!z3 && cw1Var.f6) {
                            e51 e51Var = cw1Var.Y1;
                            if (e51Var == null || !e51Var.isShowing()) {
                                os1 os1Var = cw1Var.a0;
                                if (os1Var == null || os1Var.getTrendingStickersAlert() == null || !cw1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        gk5 gk5Var;
        qu1 qu1Var = this.x;
        cw1 cw1Var = qu1Var.H0;
        if (cw1Var.getParentLayout() == null || !((ActionBarLayout) cw1Var.getParentLayout()).n) {
            cw1Var.V9 = f;
            cw1Var.W9 = f2;
            e51 e51Var = cw1Var.Y1;
            if (e51Var == null || !e51Var.isShowing()) {
                aVar = ((e) cw1Var).actionBar;
                aVar.setTranslationY(f);
                it1 it1Var = cw1Var.Qb;
                if (it1Var != null) {
                    float f3 = cw1Var.V9;
                    at1 at1Var = cw1Var.D1;
                    if (at1Var != null) {
                        i = at1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    it1Var.setTranslationY(f3 + i);
                }
                gk5 gk5Var2 = cw1Var.L1;
                if (gk5Var2 != null) {
                    gk5Var2.setTranslationY(f);
                }
                gk5 gk5Var3 = cw1Var.K1;
                if (gk5Var3 != null) {
                    gk5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = cw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                cw1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                cw1Var.m1.setBackgroundTranslation(i2);
                r rVar = cw1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                z81 z81Var = cw1Var.N2;
                if (z81Var != null) {
                    ul0 ul0Var = (ul0) z81Var.b;
                    ul0Var.u = f;
                    ul0Var.d.invalidate();
                }
                cw1Var.setFragmentPanTranslationOffset(i2);
                cw1Var.N7();
                cw1Var.P7();
            } else {
                qu1Var.setNonNoveTranslation(f);
            }
            cw1Var.A0.invalidate();
            u31 u31Var = u31.x;
            if (u31Var != null && cw1Var.Wc != null) {
                u31Var.l();
            }
            if (pl.Q1() && (cw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) cw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof sl3) {
                    sl3 sl3Var = (sl3) lastFragment;
                    sl3Var.x1 = f;
                    sl3Var.u5();
                }
            }
            gk5 gk5Var4 = cw1Var.H2;
            if (gk5Var4 != null && gk5Var4.W) {
                gk5Var4.y(cw1Var.a0.getAudioVideoButtonContainer(), false);
            }
            is1 is1Var = cw1Var.m2;
            if (is1Var != null && (gk5Var = is1Var.B0) != null) {
                gk5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        pw1 pw1Var;
        cw1 cw1Var = this.x.H0;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null && (pw1Var = os1Var.v0) != null) {
            pw1Var.run();
            os1Var.v0 = null;
        }
        gk5 gk5Var = cw1Var.H2;
        if (gk5Var != null && gk5Var.W) {
            gk5Var.y(cw1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        ix1 ix1Var;
        cw1 cw1Var = this.x.H0;
        cw1Var.R4 = true;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            if (z && (ix1Var = os1Var.W) != null) {
                pl.r(ix1Var);
                os1Var.W.run();
            }
            lk1 lk1Var = os1Var.a0;
            if (lk1Var != null) {
                pl.r(lk1Var);
                os1Var.a0.run();
            }
        }
        gk5 gk5Var = cw1Var.u2;
        if (gk5Var != null) {
            gk5Var.f(false);
        }
        gk5 gk5Var2 = cw1Var.P1;
        if (gk5Var2 != null) {
            gk5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        qu1 qu1Var = this.x;
        cw1 cw1Var = qu1Var.H0;
        if (qu1Var.getKeyboardHeight() <= pl.M(20.0f) && cw1Var.a0.T0()) {
            return cw1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
