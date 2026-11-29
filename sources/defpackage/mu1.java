package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class mu1 extends hb {
    public final nu1 x;

    public mu1(nu1 nu1Var, nu1 nu1Var2) {
        super(nu1Var2);
        this.x = nu1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        zv1 zv1Var = this.x.D0;
        qm5 parentLayout = zv1Var.getParentLayout();
        if (!zv1Var.nb) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) zv1Var).inBubbleMode;
                if (!z2 && !hm.E && parentLayout != null && zv1Var.Na <= 0 && System.currentTimeMillis() - zv1Var.ca >= 250) {
                    if ((zv1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) zv1Var).isPaused;
                        if (!z3 && zv1Var.f6) {
                            f51 f51Var = zv1Var.Y1;
                            if (f51Var == null || !f51Var.isShowing()) {
                                ns1 ns1Var = zv1Var.a0;
                                if (ns1Var == null || ns1Var.getTrendingStickersAlert() == null || !zv1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        ei5 ei5Var;
        nu1 nu1Var = this.x;
        zv1 zv1Var = nu1Var.D0;
        if (zv1Var.getParentLayout() == null || !((ActionBarLayout) zv1Var.getParentLayout()).n) {
            zv1Var.U9 = f;
            zv1Var.V9 = f2;
            f51 f51Var = zv1Var.Y1;
            if (f51Var == null || !f51Var.isShowing()) {
                aVar = ((e) zv1Var).actionBar;
                aVar.setTranslationY(f);
                gt1 gt1Var = zv1Var.Nb;
                if (gt1Var != null) {
                    float f3 = zv1Var.U9;
                    zs1 zs1Var = zv1Var.D1;
                    if (zs1Var != null) {
                        i = zs1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    gt1Var.setTranslationY(f3 + i);
                }
                ei5 ei5Var2 = zv1Var.L1;
                if (ei5Var2 != null) {
                    ei5Var2.setTranslationY(f);
                }
                ei5 ei5Var3 = zv1Var.K1;
                if (ei5Var3 != null) {
                    ei5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = zv1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                zv1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                zv1Var.m1.setBackgroundTranslation(i2);
                r rVar = zv1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                b91 b91Var = zv1Var.N2;
                if (b91Var != null) {
                    wl0 wl0Var = (wl0) b91Var.b;
                    wl0Var.u = f;
                    wl0Var.d.invalidate();
                }
                zv1Var.setFragmentPanTranslationOffset(i2);
                zv1Var.O7();
                zv1Var.Q7();
            } else {
                nu1Var.setNonNoveTranslation(f);
            }
            zv1Var.A0.invalidate();
            v31 v31Var = v31.x;
            if (v31Var != null && zv1Var.Vc != null) {
                v31Var.l();
            }
            if (hm.O1() && (zv1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) zv1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof bl3) {
                    bl3 bl3Var = (bl3) lastFragment;
                    bl3Var.x1 = f;
                    bl3Var.u5();
                }
            }
            ei5 ei5Var4 = zv1Var.H2;
            if (ei5Var4 != null && ei5Var4.W) {
                ei5Var4.y(zv1Var.a0.getAudioVideoButtonContainer(), false);
            }
            hs1 hs1Var = zv1Var.m2;
            if (hs1Var != null && (ei5Var = hs1Var.B0) != null) {
                ei5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        ow1 ow1Var;
        zv1 zv1Var = this.x.D0;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null && (ow1Var = ns1Var.v0) != null) {
            ow1Var.run();
            ns1Var.v0 = null;
        }
        ei5 ei5Var = zv1Var.H2;
        if (ei5Var != null && ei5Var.W) {
            ei5Var.y(zv1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(int i, boolean z) {
        ix1 ix1Var;
        zv1 zv1Var = this.x.D0;
        zv1Var.R4 = true;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            if (z && (ix1Var = ns1Var.W) != null) {
                hm.r(ix1Var);
                ns1Var.W.run();
            }
            vj1 vj1Var = ns1Var.a0;
            if (vj1Var != null) {
                hm.r(vj1Var);
                ns1Var.a0.run();
            }
        }
        ei5 ei5Var = zv1Var.u2;
        if (ei5Var != null) {
            ei5Var.f(false);
        }
        ei5 ei5Var2 = zv1Var.P1;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        nu1 nu1Var = this.x;
        zv1 zv1Var = nu1Var.D0;
        if (nu1Var.getKeyboardHeight() <= hm.L(20.0f) && zv1Var.a0.V0()) {
            return zv1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
