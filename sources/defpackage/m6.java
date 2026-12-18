package defpackage;

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.b;
import org.telegram.ui.ActionBar.e;
public final class m6 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final ActionBarLayout d;

    public m6(ActionBarLayout actionBarLayout, boolean z, boolean z2, boolean z3) {
        this.d = actionBarLayout;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override
    public final void run() {
        float f;
        Integer num;
        float interpolation;
        ActionBarLayout actionBarLayout = this.d;
        if (actionBarLayout.N0 != this) {
            return;
        }
        Integer num2 = null;
        actionBarLayout.N0 = null;
        boolean z = this.a;
        if (z) {
            actionBarLayout.F0 = System.currentTimeMillis();
        }
        long nanoTime = System.nanoTime() / 1000000;
        long j = nanoTime - actionBarLayout.P0;
        if (j > 40 && z) {
            j = 0;
        } else if (j > 18) {
            j = 18;
        }
        actionBarLayout.P0 = nanoTime;
        boolean z2 = this.c;
        boolean z3 = this.b;
        if (z3 && z2) {
            f = 190.0f;
        } else {
            f = 150.0f;
        }
        float f2 = (((float) j) / f) + actionBarLayout.O0;
        actionBarLayout.O0 = f2;
        if (f2 > 1.0f) {
            actionBarLayout.O0 = 1.0f;
            f2 = 1.0f;
        }
        e eVar = actionBarLayout.L;
        if (eVar != null) {
            eVar.onTransitionAnimationProgress(true, f2);
        }
        e eVar2 = actionBarLayout.M;
        if (eVar2 != null) {
            eVar2.onTransitionAnimationProgress(false, actionBarLayout.O0);
        }
        e eVar3 = actionBarLayout.M;
        if (eVar3 != null) {
            num = Integer.valueOf(eVar3.getNavigationBarColor());
        } else {
            num = null;
        }
        e eVar4 = actionBarLayout.L;
        if (eVar4 != null) {
            num2 = Integer.valueOf(eVar4.getNavigationBarColor());
        }
        e eVar5 = actionBarLayout.M;
        if (eVar5 != null && eVar5.isSupportEdgeToEdge() && num2 != null) {
            num = num2;
        }
        e eVar6 = actionBarLayout.L;
        if (eVar6 != null && eVar6.isSupportEdgeToEdge() && num != null) {
            num2 = num;
        }
        if (actionBarLayout.L != null && num != null && num2 != null) {
            int f3 = lq2.f(dff.a(actionBarLayout.O0 * 4.0f, 0.0f, 1.0f), num.intValue(), num2.intValue());
            l6 l6Var = actionBarLayout.K;
            if (l6Var != null && l6Var.sheetsStack != null) {
                for (int i = 0; i < actionBarLayout.K.sheetsStack.size(); i++) {
                    uh0 uh0Var = actionBarLayout.K.sheetsStack.get(i);
                    if (uh0Var.w()) {
                        f3 = uh0Var.e(f3);
                    }
                }
            }
            actionBarLayout.L.setNavigationBarColor(f3);
        }
        if (z3) {
            if (z2) {
                interpolation = actionBarLayout.Q.getInterpolation(actionBarLayout.O0);
            } else {
                interpolation = i83.h.getInterpolation(actionBarLayout.O0);
            }
        } else {
            interpolation = actionBarLayout.P.getInterpolation(actionBarLayout.O0);
        }
        if (z2) {
            float a = dff.a(interpolation, 0.0f, 1.0f);
            actionBarLayout.s.setAlpha(a);
            b bVar = actionBarLayout.s;
            if (z3) {
                float f4 = (0.3f * interpolation) + 0.7f;
                bVar.setScaleX(f4);
                actionBarLayout.s.setScaleY(f4);
                if (actionBarLayout.N != null) {
                    float f5 = 1.0f - interpolation;
                    actionBarLayout.s.setTranslationY(cm.M(40.0f) * f5);
                    actionBarLayout.N.setTranslationY((-cm.M(70.0f)) * f5);
                    float f6 = (interpolation * 0.05f) + 0.95f;
                    actionBarLayout.N.setScaleX(f6);
                    actionBarLayout.N.setScaleY(f6);
                }
                actionBarLayout.r.setAlpha((int) (46.0f * a));
                j6c.p0.setAlpha((int) (a * 255.0f));
                actionBarLayout.s.invalidate();
                actionBarLayout.invalidate();
            } else {
                bVar.setTranslationX((1.0f - interpolation) * cm.M(48.0f));
            }
        } else {
            float f7 = 1.0f - interpolation;
            float a2 = dff.a(f7, 0.0f, 1.0f);
            actionBarLayout.w.setAlpha(a2);
            b bVar2 = actionBarLayout.w;
            if (z3) {
                float f8 = (f7 * 0.1f) + 0.9f;
                bVar2.setScaleX(f8);
                actionBarLayout.w.setScaleY(f8);
                actionBarLayout.r.setAlpha((int) (46.0f * a2));
                if (actionBarLayout.N == null) {
                    j6c.p0.setAlpha((int) (a2 * 255.0f));
                }
                actionBarLayout.s.invalidate();
                actionBarLayout.invalidate();
            } else {
                bVar2.setTranslationX(cm.M(48.0f) * interpolation);
            }
        }
        if (actionBarLayout.O0 < 1.0f) {
            actionBarLayout.f0(z2, false, z3);
        } else {
            actionBarLayout.D(false);
        }
    }
}
