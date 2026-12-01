package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class bu1 extends gb {
    public final cu1 x;

    public bu1(cu1 cu1Var, cu1 cu1Var2) {
        super(cu1Var2);
        this.x = cu1Var;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3;
        ov1 ov1Var = this.x.D0;
        wn5 parentLayout = ov1Var.getParentLayout();
        if (!ov1Var.ob) {
            z = ((e) ov1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) ov1Var).inBubbleMode;
                if (!z2 && !gl.E && parentLayout != null && ov1Var.Oa <= 0 && System.currentTimeMillis() - ov1Var.da >= 250) {
                    if ((ov1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).z()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) ov1Var).isPaused;
                        if (!z3 && ov1Var.f6) {
                            r41 r41Var = ov1Var.Y1;
                            if (r41Var == null || !r41Var.isShowing()) {
                                as1 as1Var = ov1Var.a0;
                                if (as1Var == null || as1Var.getTrendingStickersAlert() == null || !ov1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        kj5 kj5Var;
        cu1 cu1Var = this.x;
        ov1 ov1Var = cu1Var.D0;
        if (ov1Var.getParentLayout() == null || !((ActionBarLayout) ov1Var.getParentLayout()).n) {
            ov1Var.V9 = f;
            ov1Var.W9 = f2;
            r41 r41Var = ov1Var.Y1;
            if (r41Var == null || !r41Var.isShowing()) {
                aVar = ((e) ov1Var).actionBar;
                aVar.setTranslationY(f);
                us1 us1Var = ov1Var.Qb;
                if (us1Var != null) {
                    float f3 = ov1Var.V9;
                    ms1 ms1Var = ov1Var.D1;
                    if (ms1Var != null) {
                        i = ms1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    us1Var.setTranslationY(f3 + i);
                }
                kj5 kj5Var2 = ov1Var.L1;
                if (kj5Var2 != null) {
                    kj5Var2.setTranslationY(f);
                }
                kj5 kj5Var3 = ov1Var.K1;
                if (kj5Var3 != null) {
                    kj5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = ov1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                ov1Var.R.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                ov1Var.m1.setBackgroundTranslation(i2);
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                m81 m81Var = ov1Var.N2;
                if (m81Var != null) {
                    hl0 hl0Var = (hl0) m81Var.b;
                    hl0Var.u = f;
                    hl0Var.d.invalidate();
                }
                ov1Var.setFragmentPanTranslationOffset(i2);
                ov1Var.M7();
                ov1Var.O7();
            } else {
                cu1Var.setNonNoveTranslation(f);
            }
            ov1Var.A0.invalidate();
            h31 h31Var = h31.x;
            if (h31Var != null && ov1Var.Wc != null) {
                h31Var.l();
            }
            if (gl.P1() && (ov1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) ov1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof yk3) {
                    yk3 yk3Var = (yk3) lastFragment;
                    yk3Var.x1 = f;
                    yk3Var.t5();
                }
            }
            kj5 kj5Var4 = ov1Var.H2;
            if (kj5Var4 != null && kj5Var4.W) {
                kj5Var4.y(ov1Var.a0.getAudioVideoButtonContainer(), false);
            }
            ur1 ur1Var = ov1Var.m2;
            if (ur1Var != null && (kj5Var = ur1Var.B0) != null) {
                kj5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        bw1 bw1Var;
        ov1 ov1Var = this.x.D0;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null && (bw1Var = as1Var.v0) != null) {
            bw1Var.run();
            as1Var.v0 = null;
        }
        kj5 kj5Var = ov1Var.H2;
        if (kj5Var != null && kj5Var.W) {
            kj5Var.y(ov1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        uw1 uw1Var;
        ov1 ov1Var = this.x.D0;
        ov1Var.R4 = true;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            if (z && (uw1Var = as1Var.W) != null) {
                gl.r(uw1Var);
                as1Var.W.run();
            }
            xj1 xj1Var = as1Var.a0;
            if (xj1Var != null) {
                gl.r(xj1Var);
                as1Var.a0.run();
            }
        }
        kj5 kj5Var = ov1Var.u2;
        if (kj5Var != null) {
            kj5Var.f(false);
        }
        kj5 kj5Var2 = ov1Var.P1;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        cu1 cu1Var = this.x;
        ov1 ov1Var = cu1Var.D0;
        if (cu1Var.getKeyboardHeight() <= gl.M(20.0f) && ov1Var.a0.U0()) {
            return ov1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
