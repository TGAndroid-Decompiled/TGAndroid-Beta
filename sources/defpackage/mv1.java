package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
public final class mv1 extends kb {
    public final nv1 x;

    public mv1(nv1 nv1Var, nv1 nv1Var2) {
        super(nv1Var2);
        this.x = nv1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        zw1 zw1Var = this.x.r0;
        aw5 parentLayout = zw1Var.getParentLayout();
        if (!zw1Var.vb) {
            z = ((e) zw1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) zw1Var).inBubbleMode;
                if (!z2 && !cm.E && parentLayout != null && zw1Var.Va <= 0 && System.currentTimeMillis() - zw1Var.ka >= 250) {
                    if ((zw1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).y()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) zw1Var).isPaused;
                        if (!z3 && zw1Var.i6) {
                            f61 f61Var = zw1Var.b2;
                            if (f61Var == null || !f61Var.isShowing()) {
                                ot1 ot1Var = zw1Var.d0;
                                if (ot1Var == null || ot1Var.getTrendingStickersAlert() == null || !zw1Var.d0.getTrendingStickersAlert().isShowing()) {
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
        pr5 pr5Var;
        nv1 nv1Var = this.x;
        zw1 zw1Var = nv1Var.r0;
        if (zw1Var.getParentLayout() == null || !((ActionBarLayout) zw1Var.getParentLayout()).n) {
            zw1Var.Z9 = f;
            f61 f61Var = zw1Var.b2;
            if (f61Var == null || !f61Var.isShowing()) {
                aVar = ((e) zw1Var).actionBar;
                aVar.setTranslationY(f);
                fu1 fu1Var = zw1Var.cc;
                if (fu1Var != null) {
                    float f3 = zw1Var.Z9;
                    zt1 zt1Var = zw1Var.G1;
                    if (zt1Var != null) {
                        i = zt1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    fu1Var.setTranslationY(f3 + i);
                }
                pr5 pr5Var2 = zw1Var.O1;
                if (pr5Var2 != null) {
                    pr5Var2.setTranslationY(f);
                }
                pr5 pr5Var3 = zw1Var.N1;
                if (pr5Var3 != null) {
                    pr5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = zw1Var.i1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                zw1Var.U.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                zw1Var.p1.setBackgroundTranslation(i2);
                s sVar = zw1Var.t3;
                if (sVar != null) {
                    sVar.A0 = 0.5f * f;
                    sVar.c0();
                }
                ea1 ea1Var = zw1Var.Q2;
                if (ea1Var != null) {
                    wm0 wm0Var = (wm0) ea1Var.b;
                    wm0Var.u = f;
                    wm0Var.d.invalidate();
                }
                zw1Var.setFragmentPanTranslationOffset(i2);
                zw1Var.R7();
                zw1Var.T7();
            } else {
                nv1Var.setNonNoveTranslation(f);
            }
            zw1Var.D0.invalidate();
            w41 w41Var = w41.x;
            if (w41Var != null && zw1Var.id != null) {
                w41Var.l();
            }
            if (cm.R1() && (zw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) zw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof bp3) {
                    bp3 bp3Var = (bp3) lastFragment;
                    bp3Var.A1 = f;
                    bp3Var.D5();
                }
            }
            pr5 pr5Var4 = zw1Var.K2;
            if (pr5Var4 != null && pr5Var4.c0) {
                pr5Var4.z(zw1Var.d0.getAudioVideoButtonContainer(), false);
            }
            it1 it1Var = zw1Var.p2;
            if (it1Var != null && (pr5Var = it1Var.E0) != null) {
                pr5Var.A();
            }
        }
    }

    @Override
    public final void f() {
        ox1 ox1Var;
        zw1 zw1Var = this.x.r0;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null && (ox1Var = ot1Var.y0) != null) {
            ox1Var.run();
            ot1Var.y0 = null;
        }
        pr5 pr5Var = zw1Var.K2;
        if (pr5Var != null && pr5Var.c0) {
            pr5Var.z(zw1Var.d0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        iy1 iy1Var;
        zw1 zw1Var = this.x.r0;
        zw1Var.U4 = true;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            if (z && (iy1Var = ot1Var.c0) != null) {
                cm.r(iy1Var);
                ot1Var.c0.run();
            }
            bl1 bl1Var = ot1Var.d0;
            if (bl1Var != null) {
                cm.r(bl1Var);
                ot1Var.d0.run();
            }
        }
        pr5 pr5Var = zw1Var.x2;
        if (pr5Var != null) {
            pr5Var.f(false);
        }
        pr5 pr5Var2 = zw1Var.S1;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        nv1 nv1Var = this.x;
        zw1 zw1Var = nv1Var.r0;
        if (nv1Var.getKeyboardHeight() <= cm.M(20.0f) && zw1Var.d0.W0()) {
            return zw1Var.d0.getEmojiPadding();
        }
        return 0;
    }
}
