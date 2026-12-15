package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class tu1 extends kb {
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
        gw1 gw1Var = this.x.o0;
        dr5 parentLayout = gw1Var.getParentLayout();
        if (!gw1Var.rb) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) gw1Var).inBubbleMode;
                if (!z2 && !bm.E && parentLayout != null && gw1Var.Ra <= 0 && System.currentTimeMillis() - gw1Var.ga >= 250) {
                    if ((gw1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).y()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) gw1Var).isPaused;
                        if (!z3 && gw1Var.f6) {
                            o51 o51Var = gw1Var.Y1;
                            if (o51Var == null || !o51Var.isShowing()) {
                                ws1 ws1Var = gw1Var.a0;
                                if (ws1Var == null || ws1Var.getTrendingStickersAlert() == null || !gw1Var.a0.getTrendingStickersAlert().isShowing()) {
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
        sm5 sm5Var;
        uu1 uu1Var = this.x;
        gw1 gw1Var = uu1Var.o0;
        if (gw1Var.getParentLayout() == null || !((ActionBarLayout) gw1Var.getParentLayout()).n) {
            gw1Var.V9 = f;
            o51 o51Var = gw1Var.Y1;
            if (o51Var == null || !o51Var.isShowing()) {
                aVar = ((e) gw1Var).actionBar;
                aVar.setTranslationY(f);
                nt1 nt1Var = gw1Var.Yb;
                if (nt1Var != null) {
                    float f3 = gw1Var.V9;
                    ht1 ht1Var = gw1Var.D1;
                    if (ht1Var != null) {
                        i = ht1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    nt1Var.setTranslationY(f3 + i);
                }
                sm5 sm5Var2 = gw1Var.L1;
                if (sm5Var2 != null) {
                    sm5Var2.setTranslationY(f);
                }
                sm5 sm5Var3 = gw1Var.K1;
                if (sm5Var3 != null) {
                    sm5Var3.setTranslationY(f);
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
                n91 n91Var = gw1Var.N2;
                if (n91Var != null) {
                    gm0 gm0Var = (gm0) n91Var.b;
                    gm0Var.u = f;
                    gm0Var.d.invalidate();
                }
                gw1Var.setFragmentPanTranslationOffset(i2);
                gw1Var.K7();
                gw1Var.M7();
            } else {
                uu1Var.setNonNoveTranslation(f);
            }
            gw1Var.A0.invalidate();
            e41 e41Var = e41.x;
            if (e41Var != null && gw1Var.ed != null) {
                e41Var.l();
            }
            if (bm.R1() && (gw1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) gw1Var.getParentActivity()).N().getLastFragment();
                if (lastFragment instanceof nm3) {
                    nm3 nm3Var = (nm3) lastFragment;
                    nm3Var.x1 = f;
                    nm3Var.v5();
                }
            }
            sm5 sm5Var4 = gw1Var.H2;
            if (sm5Var4 != null && sm5Var4.W) {
                sm5Var4.y(gw1Var.a0.getAudioVideoButtonContainer(), false);
            }
            qs1 qs1Var = gw1Var.m2;
            if (qs1Var != null && (sm5Var = qs1Var.B0) != null) {
                sm5Var.z();
            }
        }
    }

    @Override
    public final void f() {
        uw1 uw1Var;
        gw1 gw1Var = this.x.o0;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null && (uw1Var = ws1Var.v0) != null) {
            uw1Var.run();
            ws1Var.v0 = null;
        }
        sm5 sm5Var = gw1Var.H2;
        if (sm5Var != null && sm5Var.W) {
            sm5Var.y(gw1Var.a0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        mx1 mx1Var;
        gw1 gw1Var = this.x.o0;
        gw1Var.R4 = true;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            if (z && (mx1Var = ws1Var.W) != null) {
                bm.r(mx1Var);
                ws1Var.W.run();
            }
            hk1 hk1Var = ws1Var.a0;
            if (hk1Var != null) {
                bm.r(hk1Var);
                ws1Var.a0.run();
            }
        }
        sm5 sm5Var = gw1Var.u2;
        if (sm5Var != null) {
            sm5Var.f(false);
        }
        sm5 sm5Var2 = gw1Var.P1;
        if (sm5Var2 != null) {
            sm5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        uu1 uu1Var = this.x;
        gw1 gw1Var = uu1Var.o0;
        if (uu1Var.getKeyboardHeight() <= bm.M(20.0f) && gw1Var.a0.T0()) {
            return gw1Var.a0.getEmojiPadding();
        }
        return 0;
    }
}
