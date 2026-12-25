package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
public final class iw1 extends kb {
    public final jw1 x;

    public iw1(jw1 jw1Var, jw1 jw1Var2) {
        super(jw1Var2);
        this.x = jw1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        wx1 wx1Var = this.x.s0;
        dx5 parentLayout = wx1Var.getParentLayout();
        if (!wx1Var.xb) {
            z = ((e) wx1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) wx1Var).inBubbleMode;
                if (!z2 && !cn.E && parentLayout != null && wx1Var.Xa <= 0 && System.currentTimeMillis() - wx1Var.ma >= 250) {
                    if ((wx1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) wx1Var).isPaused;
                        if (!z3 && wx1Var.j6) {
                            d71 d71Var = wx1Var.c2;
                            if (d71Var == null || !d71Var.isShowing()) {
                                ju1 ju1Var = wx1Var.e0;
                                if (ju1Var == null || ju1Var.getTrendingStickersAlert() == null || !wx1Var.e0.getTrendingStickersAlert().isShowing()) {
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
        ss5 ss5Var;
        jw1 jw1Var = this.x;
        wx1 wx1Var = jw1Var.s0;
        if (wx1Var.getParentLayout() == null || !((ActionBarLayout) wx1Var.getParentLayout()).n) {
            wx1Var.ba = f;
            d71 d71Var = wx1Var.c2;
            if (d71Var == null || !d71Var.isShowing()) {
                aVar = ((e) wx1Var).actionBar;
                aVar.setTranslationY(f);
                bv1 bv1Var = wx1Var.ec;
                if (bv1Var != null) {
                    float f3 = wx1Var.ba;
                    uu1 uu1Var = wx1Var.H1;
                    if (uu1Var != null) {
                        i = uu1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    bv1Var.setTranslationY(f3 + i);
                }
                ss5 ss5Var2 = wx1Var.P1;
                if (ss5Var2 != null) {
                    ss5Var2.setTranslationY(f);
                }
                ss5 ss5Var3 = wx1Var.O1;
                if (ss5Var3 != null) {
                    ss5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = wx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                wx1Var.V.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                wx1Var.q1.setBackgroundTranslation(i2);
                s sVar = wx1Var.u3;
                if (sVar != null) {
                    sVar.A0 = 0.5f * f;
                    sVar.f0();
                }
                cb1 cb1Var = wx1Var.R2;
                if (cb1Var != null) {
                    wn0 wn0Var = (wn0) cb1Var.b;
                    wn0Var.u = f;
                    wn0Var.d.invalidate();
                }
                wx1Var.setFragmentPanTranslationOffset(i2);
                wx1Var.T7();
                wx1Var.V7();
            } else {
                jw1Var.setNonNoveTranslation(f);
            }
            wx1Var.E0.invalidate();
            u51 u51Var = u51.x;
            if (u51Var != null && wx1Var.md != null) {
                u51Var.l();
            }
            if (cn.S1() && (wx1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) wx1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof eq3) {
                    eq3 eq3Var = (eq3) lastFragment;
                    eq3Var.A1 = f;
                    eq3Var.C5();
                }
            }
            ss5 ss5Var4 = wx1Var.L2;
            if (ss5Var4 != null && ss5Var4.c0) {
                ss5Var4.A(wx1Var.e0.getAudioVideoButtonContainer(), false);
            }
            du1 du1Var = wx1Var.q2;
            if (du1Var != null && (ss5Var = du1Var.E0) != null) {
                ss5Var.B();
            }
        }
    }

    @Override
    public final void f() {
        ky1 ky1Var;
        wx1 wx1Var = this.x.s0;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null && (ky1Var = ju1Var.y0) != null) {
            ky1Var.run();
            ju1Var.y0 = null;
        }
        ss5 ss5Var = wx1Var.L2;
        if (ss5Var != null && ss5Var.c0) {
            ss5Var.A(wx1Var.e0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        gz1 gz1Var;
        wx1 wx1Var = this.x.s0;
        wx1Var.V4 = true;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            if (z && (gz1Var = ju1Var.c0) != null) {
                cn.r(gz1Var);
                ju1Var.c0.run();
            }
            bl1 bl1Var = ju1Var.d0;
            if (bl1Var != null) {
                cn.r(bl1Var);
                ju1Var.d0.run();
            }
        }
        ss5 ss5Var = wx1Var.y2;
        if (ss5Var != null) {
            ss5Var.f(false);
        }
        ss5 ss5Var2 = wx1Var.T1;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        jw1 jw1Var = this.x;
        wx1 wx1Var = jw1Var.s0;
        if (jw1Var.getKeyboardHeight() <= cn.M(20.0f) && wx1Var.e0.Z0()) {
            return wx1Var.e0.getEmojiPadding();
        }
        return 0;
    }
}
