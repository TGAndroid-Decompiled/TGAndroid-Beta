package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public final class mu1 extends kb {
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
        zv1 zv1Var = this.x.o0;
        tr5 parentLayout = zv1Var.getParentLayout();
        if (!zv1Var.tb) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                z2 = ((e) zv1Var).inBubbleMode;
                if (!z2 && !bm.E && parentLayout != null && zv1Var.Ta <= 0 && System.currentTimeMillis() - zv1Var.ia >= 250) {
                    if ((zv1Var != parentLayout.getLastFragment() || !((ActionBarLayout) parentLayout).y()) && !((ActionBarLayout) parentLayout).n) {
                        z3 = ((e) zv1Var).isPaused;
                        if (!z3 && zv1Var.g6) {
                            l51 l51Var = zv1Var.Z1;
                            if (l51Var == null || !l51Var.isShowing()) {
                                ps1 ps1Var = zv1Var.b0;
                                if (ps1Var == null || ps1Var.getTrendingStickersAlert() == null || !zv1Var.b0.getTrendingStickersAlert().isShowing()) {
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
        in5 in5Var;
        nu1 nu1Var = this.x;
        zv1 zv1Var = nu1Var.o0;
        if (zv1Var.getParentLayout() == null || !((ActionBarLayout) zv1Var.getParentLayout()).n) {
            zv1Var.X9 = f;
            l51 l51Var = zv1Var.Z1;
            if (l51Var == null || !l51Var.isShowing()) {
                aVar = ((e) zv1Var).actionBar;
                aVar.setTranslationY(f);
                gt1 gt1Var = zv1Var.bc;
                if (gt1Var != null) {
                    float f3 = zv1Var.X9;
                    at1 at1Var = zv1Var.E1;
                    if (at1Var != null) {
                        i = at1Var.getCurrentHeight();
                    } else {
                        i = 0;
                    }
                    gt1Var.setTranslationY(f3 + i);
                }
                in5 in5Var2 = zv1Var.M1;
                if (in5Var2 != null) {
                    in5Var2.setTranslationY(f);
                }
                in5 in5Var3 = zv1Var.L1;
                if (in5Var3 != null) {
                    in5Var3.setTranslationY(f);
                }
                FrameLayout frameLayout = zv1Var.g1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(f / 2.0f);
                }
                zv1Var.S.setTranslationY(f / 2.0f);
                int i2 = (int) f;
                zv1Var.n1.setBackgroundTranslation(i2);
                r rVar = zv1Var.r3;
                if (rVar != null) {
                    float f4 = 0.5f * f;
                    rVar.y0 = f4;
                    rVar.w.setTranslationY(rVar.z0 + f4);
                }
                k91 k91Var = zv1Var.O2;
                if (k91Var != null) {
                    fm0 fm0Var = (fm0) k91Var.b;
                    fm0Var.u = f;
                    fm0Var.d.invalidate();
                }
                zv1Var.setFragmentPanTranslationOffset(i2);
                zv1Var.L7();
                zv1Var.N7();
            } else {
                nu1Var.setNonNoveTranslation(f);
            }
            zv1Var.B0.invalidate();
            b41 b41Var = b41.x;
            if (b41Var != null && zv1Var.hd != null) {
                b41Var.l();
            }
            if (bm.S1() && (zv1Var.getParentActivity() instanceof LaunchActivity)) {
                e lastFragment = ((LaunchActivity) zv1Var.getParentActivity()).O().getLastFragment();
                if (lastFragment instanceof om3) {
                    om3 om3Var = (om3) lastFragment;
                    om3Var.x1 = f;
                    om3Var.v5();
                }
            }
            in5 in5Var4 = zv1Var.I2;
            if (in5Var4 != null && in5Var4.W) {
                in5Var4.z(zv1Var.b0.getAudioVideoButtonContainer(), false);
            }
            js1 js1Var = zv1Var.n2;
            if (js1Var != null && (in5Var = js1Var.B0) != null) {
                in5Var.A();
            }
        }
    }

    @Override
    public final void f() {
        ow1 ow1Var;
        zv1 zv1Var = this.x.o0;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null && (ow1Var = ps1Var.v0) != null) {
            ow1Var.run();
            ps1Var.v0 = null;
        }
        in5 in5Var = zv1Var.I2;
        if (in5Var != null && in5Var.W) {
            in5Var.z(zv1Var.b0.getAudioVideoButtonContainer(), false);
        }
    }

    @Override
    public final void g(boolean z) {
        gx1 gx1Var;
        zv1 zv1Var = this.x.o0;
        zv1Var.S4 = true;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            if (z && (gx1Var = ps1Var.W) != null) {
                bm.r(gx1Var);
                ps1Var.W.run();
            }
            ek1 ek1Var = ps1Var.a0;
            if (ek1Var != null) {
                bm.r(ek1Var);
                ps1Var.a0.run();
            }
        }
        in5 in5Var = zv1Var.v2;
        if (in5Var != null) {
            in5Var.f(false);
        }
        in5 in5Var2 = zv1Var.Q1;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
    }

    @Override
    public final int i() {
        nu1 nu1Var = this.x;
        zv1 zv1Var = nu1Var.o0;
        if (nu1Var.getKeyboardHeight() <= bm.M(20.0f) && zv1Var.b0.U0()) {
            return zv1Var.b0.getEmojiPadding();
        }
        return 0;
    }
}
