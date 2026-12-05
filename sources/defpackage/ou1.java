package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class ou1 extends hb {
    public final pu1 x;

    public ou1(pu1 pu1Var, pu1 pu1Var2) {
        super(pu1Var2);
        this.x = pu1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        bw1 bw1Var = this.x.H0;
        zo5 parentLayout = bw1Var.getParentLayout();
        if (!bw1Var.ob) {
            z = ((e) bw1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) bw1Var).inBubbleMode;
                if (!z2 && !pl.E && parentLayout != null && bw1Var.Oa <= 0 && System.currentTimeMillis() - bw1Var.da >= 250) {
                    if ((bw1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) bw1Var).isPaused;
                        if (!z3 && bw1Var.f6) {
                            e51 e51Var = bw1Var.Y1;
                            if (e51Var == null || !e51Var.isShowing()) {
                                ns1 ns1Var = bw1Var.a0;
                                if (ns1Var == null || ns1Var.getTrendingStickersAlert() == null || !bw1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        ok5 ok5Var;
        pu1 pu1Var = this.x;
        bw1 bw1Var = pu1Var.H0;
        if (bw1Var.getParentLayout() == null || !((ActionBarLayout) bw1Var.getParentLayout()).n) {
            bw1Var.V9 = f;
            bw1Var.W9 = f2;
            e51 e51Var = bw1Var.Y1;
            if (e51Var == null || !e51Var.isShowing()) {
                aVar = ((e) bw1Var).actionBar;
                aVar.setTranslationY(f);
                ht1 ht1Var = bw1Var.Vb;
                if (ht1Var != null) {
                    float f3 = bw1Var.V9;
                    zs1 zs1Var = bw1Var.D1;
                    if (zs1Var != null) {
                        i = zs1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    ht1Var.setTranslationY(f3 + i);
                }
                ok5 ok5Var2 = bw1Var.L1;
                if (ok5Var2 != null) {
                    ok5Var2.setTranslationY(f);
                }
                ok5 ok5Var3 = bw1Var.K1;
                if (ok5Var3 != null) {
                    ok5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = bw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                bw1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                bw1Var.m1.setBackgroundTranslation(i2);
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                z81 z81Var = bw1Var.N2;
                if (z81Var != null) {
                    ul0 ul0Var = (ul0) z81Var.b;
                    ul0Var.u = f;
                    ul0Var.d.invalidate();
                }
                bw1Var.setFragmentPanTranslationOffset(i2);
                bw1Var.N7();
                bw1Var.P7();
            } else {
                pu1Var.setNonNoveTranslation(f);
            }
            bw1Var.A0.invalidate();
            u31 u31Var = u31.x;
            if (u31Var != null && bw1Var.bd != null) {
                u31Var.l();
            }
            if (pl.Q1() && (bw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) bw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof rl3) {
                    rl3 rl3Var = (rl3) lastFragment;
                    rl3Var.x1 = f;
                    rl3Var.u5();
                }
            }
            ok5 ok5Var4 = bw1Var.H2;
            if (ok5Var4 != null && ok5Var4.W) {
                ok5Var4.y(bw1Var.a0.getAudioVideoButtonContainer(), false);
            }
            hs1 hs1Var = bw1Var.m2;
            if (hs1Var != null && (ok5Var = hs1Var.B0) != null) {
                ok5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        ow1 ow1Var;
        bw1 bw1Var = this.x.H0;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null && (ow1Var = ns1Var.v0) != null) {
            ow1Var.run();
            ns1Var.v0 = null;
        }
        ok5 ok5Var = bw1Var.H2;
        if (ok5Var != null && ok5Var.W) {
            ok5Var.y(bw1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        hx1 hx1Var;
        bw1 bw1Var = this.x.H0;
        bw1Var.R4 = true;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            if (z && (hx1Var = ns1Var.W) != null) {
                pl.r(hx1Var);
                ns1Var.W.run();
            }
            kk1 kk1Var = ns1Var.a0;
            if (kk1Var != null) {
                pl.r(kk1Var);
                ns1Var.a0.run();
            }
        }
        ok5 ok5Var = bw1Var.u2;
        if (ok5Var != null) {
            ok5Var.f(false);
        }
        ok5 ok5Var2 = bw1Var.P1;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        pu1 pu1Var = this.x;
        bw1 bw1Var = pu1Var.H0;
        if (pu1Var.getKeyboardHeight() <= pl.M(20.0f) && bw1Var.a0.T0()) {
            return bw1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
