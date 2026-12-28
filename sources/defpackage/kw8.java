package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class kw8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public kw8(dpa dpaVar, vf9 vf9Var) {
        this.a = (byte) 26;
        this.b = dpaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 27:
                vqa vqaVar = (vqa) this.b;
                AnimatorSet animatorSet = vqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vqaVar.h = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i = 0;
        switch (this.a) {
            case 0:
                super.onAnimationEnd(animator);
                lw8 lw8Var = (lw8) this.b;
                if (lw8Var.getParent() != null) {
                    ((ViewGroup) lw8Var.getParent()).removeView(lw8Var);
                    return;
                }
                return;
            case 1:
                hhf hhfVar = (hhf) this.b;
                if (!hhfVar.a) {
                    hhfVar.c0.w.W = true;
                    hhfVar.c0.w.invalidate();
                    return;
                }
                return;
            case 2:
                ((bz8) this.b).b.h6 = null;
                return;
            case 3:
                j09 j09Var = (j09) this.b;
                if (!j09Var.I) {
                    j09Var.setVisibility(8);
                    return;
                }
                return;
            case 4:
                r39 r39Var = (r39) this.b;
                if (animator.equals(r39Var.d)) {
                    r39Var.d = null;
                    return;
                }
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                yy8 yy8Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                yy8Var.V = 1.0f;
                yy8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                ((u69) this.b).b();
                return;
            case 7:
                ((dc9) this.b).h.setVisibility(8);
                return;
            case 8:
                ((Runnable) this.b).run();
                return;
            case 9:
                ((bd9) this.b).y.c();
                return;
            case 10:
                kf9 kf9Var = (kf9) this.b;
                View view = kf9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (kf9Var.h1()) {
                    kf9Var.invalidate();
                    return;
                }
                return;
            case 11:
                ol9 ol9Var = (ol9) this.b;
                if (!ol9Var.x) {
                    ol9Var.w.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((cs9) this.b).w = null;
                return;
            case 13:
                vw9 vw9Var = (vw9) this.b;
                if (vw9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) vw9Var.getParent()).removeView(vw9Var);
                    return;
                }
                return;
            case 14:
                b3a b3aVar = (b3a) this.b;
                if (b3aVar.s != null) {
                    b3aVar.j();
                    b3aVar.s.invalidate();
                    b3aVar.e.invalidate();
                    b3aVar.invalidate();
                    b3aVar.s = null;
                    return;
                }
                return;
            case 15:
                ((g3a) this.b).d = false;
                return;
            case 16:
                ((p5a) this.b).S0.setVisibility(8);
                return;
            case 17:
                ((c6a) this.b).d.c0.n0 = 1.0f;
                return;
            case 18:
                SecretMediaViewer secretMediaViewer = ((c6a) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 19:
                v9a v9aVar = ((m8a) this.b).e;
                v9aVar.W0.I = 0.0f;
                v9aVar.W0 = null;
                v9aVar.l0.invalidate();
                return;
            case 20:
                ep5.a();
                v9a v9aVar2 = (v9a) this.b;
                t8a t8aVar = v9aVar2.l0;
                t8a t8aVar2 = v9aVar2.l0;
                t8aVar.setLayerType(0, null);
                n8a n8aVar = v9aVar2.j0;
                n8aVar.setLayerType(0, null);
                v9aVar2.i0.setLayerType(0, null);
                v9aVar2.f0.setLayerType(0, null);
                g82 g82Var = v9aVar2.r0;
                if (g82Var != null) {
                    g82Var.setLayerType(0, null);
                }
                View view2 = v9aVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                n8aVar.a();
                v9aVar2.h0.m(false);
                yv7.e().k(102, 512);
                v9aVar2.b2.e();
                nm.h3(new pv7(yv7.e(), (byte) 3));
                v9aVar2.f();
                v9aVar2.D(1.0f);
                for (int i2 = 0; i2 < t8aVar2.getChildCount(); i2++) {
                    View childAt = t8aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = v9aVar2.h0.b.getChildCount();
                    q24 q24Var = v9aVar2.h0;
                    if (i < childCount) {
                        View childAt2 = q24Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        q24Var.b.invalidate();
                        v9aVar2.o0.invalidate();
                        t8aVar2.invalidate();
                        return;
                    }
                }
            case 21:
                ((kba) this.b).Q = null;
                return;
            case 22:
                uba ubaVar = (uba) this.b;
                ubaVar.x = null;
                ubaVar.r = 1.0f;
                ubaVar.invalidate();
                return;
            case 23:
                fga fgaVar = (fga) this.b;
                if (animator == fgaVar.h) {
                    fgaVar.h = null;
                    return;
                }
                return;
            case 24:
                ((fma) this.b).f = null;
                return;
            case 25:
                am8 am8Var = (am8) this.b;
                if (am8Var.getParent() != null) {
                    ((ViewGroup) am8Var.getParent()).removeView(am8Var);
                    return;
                }
                return;
            case 26:
                dpa dpaVar = (dpa) this.b;
                kp4 kp4Var = dpaVar.c;
                kp4Var.setAlpha(1.0f);
                vf9.w0(kp4Var);
                dpaVar.a.removeView(kp4Var);
                return;
            case 27:
                vqa vqaVar = (vqa) this.b;
                AnimatorSet animatorSet = vqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vqaVar.h = null;
                    return;
                }
                return;
            case 28:
                xqa xqaVar = (xqa) this.b;
                xqaVar.n.P0 = true;
                xqaVar.invalidate();
                return;
            default:
                xta xtaVar = (xta) this.b;
                if (xtaVar.f == animator) {
                    xtaVar.f = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((j09) obj).setVisibility(0);
                return;
            case 15:
                g3a g3aVar = (g3a) obj;
                g3aVar.d = true;
                if (g3aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) g3aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public kw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
