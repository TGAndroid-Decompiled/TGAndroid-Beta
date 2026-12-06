package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class tu1 extends jb {
    public final uu1 x;

    public tu1(uu1 uu1Var, uu1 uu1Var2) {
        super(uu1Var2);
        this.x = uu1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        gw1 gw1Var = this.x.n0;
        fp5 parentLayout = gw1Var.getParentLayout();
        if (!gw1Var.ob) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) gw1Var).inBubbleMode;
                if (!z2 && !ul.E && parentLayout != null && gw1Var.Oa <= 0 && System.currentTimeMillis() - gw1Var.da >= 250) {
                    if ((gw1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) gw1Var).isPaused;
                        if (!z3 && gw1Var.f6) {
                            j51 j51Var = gw1Var.Y1;
                            if (j51Var == null || !j51Var.isShowing()) {
                                ts1 ts1Var = gw1Var.a0;
                                if (ts1Var == null || ts1Var.getTrendingStickersAlert() == null || !gw1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        uk5 uk5Var;
        uu1 uu1Var = this.x;
        gw1 gw1Var = uu1Var.n0;
        if (gw1Var.getParentLayout() == null || !((ActionBarLayout) gw1Var.getParentLayout()).n) {
            gw1Var.V9 = f;
            gw1Var.W9 = f2;
            j51 j51Var = gw1Var.Y1;
            if (j51Var == null || !j51Var.isShowing()) {
                aVar = ((e) gw1Var).actionBar;
                aVar.setTranslationY(f);
                mt1 mt1Var = gw1Var.Vb;
                if (mt1Var != null) {
                    float f3 = gw1Var.V9;
                    ft1 ft1Var = gw1Var.D1;
                    if (ft1Var != null) {
                        i = ft1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    mt1Var.setTranslationY(f3 + i);
                }
                uk5 uk5Var2 = gw1Var.L1;
                if (uk5Var2 != null) {
                    uk5Var2.setTranslationY(f);
                }
                uk5 uk5Var3 = gw1Var.K1;
                if (uk5Var3 != null) {
                    uk5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = gw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                gw1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                gw1Var.m1.setBackgroundTranslation(i2);
                r rVar = gw1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                e91 e91Var = gw1Var.N2;
                if (e91Var != null) {
                    am0 am0Var = (am0) e91Var.b;
                    am0Var.u = f;
                    am0Var.d.invalidate();
                }
                gw1Var.setFragmentPanTranslationOffset(i2);
                gw1Var.N7();
                gw1Var.P7();
            } else {
                uu1Var.setNonNoveTranslation(f);
            }
            gw1Var.A0.invalidate();
            z31 z31Var = z31.x;
            if (z31Var != null && gw1Var.bd != null) {
                z31Var.l();
            }
            if (ul.Q1() && (gw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) gw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof xl3) {
                    xl3 xl3Var = (xl3) lastFragment;
                    xl3Var.x1 = f;
                    xl3Var.u5();
                }
            }
            uk5 uk5Var4 = gw1Var.H2;
            if (uk5Var4 != null && uk5Var4.W) {
                uk5Var4.y(gw1Var.a0.getAudioVideoButtonContainer(), false);
            }
            ns1 ns1Var = gw1Var.m2;
            if (ns1Var != null && (uk5Var = ns1Var.B0) != null) {
                uk5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        tw1 tw1Var;
        gw1 gw1Var = this.x.n0;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null && (tw1Var = ts1Var.v0) != null) {
            tw1Var.run();
            ts1Var.v0 = null;
        }
        uk5 uk5Var = gw1Var.H2;
        if (uk5Var != null && uk5Var.W) {
            uk5Var.y(gw1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        mx1 mx1Var;
        gw1 gw1Var = this.x.n0;
        gw1Var.R4 = true;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            if (z && (mx1Var = ts1Var.W) != null) {
                ul.r(mx1Var);
                ts1Var.W.run();
            }
            qk1 qk1Var = ts1Var.a0;
            if (qk1Var != null) {
                ul.r(qk1Var);
                ts1Var.a0.run();
            }
        }
        uk5 uk5Var = gw1Var.u2;
        if (uk5Var != null) {
            uk5Var.f(false);
        }
        uk5 uk5Var2 = gw1Var.P1;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        uu1 uu1Var = this.x;
        gw1 gw1Var = uu1Var.n0;
        if (uu1Var.getKeyboardHeight() <= ul.M(20.0f) && gw1Var.a0.T0()) {
            return gw1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
