package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class bt8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public bt8(ika ikaVar, cc9 cc9Var) {
        this.a = (byte) 26;
        this.b = ikaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 27:
                ula ulaVar = (ula) this.b;
                AnimatorSet animatorSet = ulaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ulaVar.h = null;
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
                ct8 ct8Var = (ct8) this.b;
                if (ct8Var.getParent() != null) {
                    ((ViewGroup) ct8Var.getParent()).removeView(ct8Var);
                    return;
                }
                return;
            case 1:
                itf itfVar = (itf) this.b;
                if (!itfVar.a) {
                    itfVar.c0.w.W = true;
                    itfVar.c0.w.invalidate();
                    return;
                }
                return;
            case 2:
                ((rv8) this.b).b.h6 = null;
                return;
            case 3:
                xw8 xw8Var = (xw8) this.b;
                if (!xw8Var.I) {
                    xw8Var.setVisibility(8);
                    return;
                }
                return;
            case 4:
                d09 d09Var = (d09) this.b;
                if (animator.equals(d09Var.d)) {
                    d09Var.d = null;
                    return;
                }
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                ov8 ov8Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                ov8Var.V = 1.0f;
                ov8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                ((e39) this.b).b();
                return;
            case 7:
                ((k89) this.b).h.setVisibility(8);
                return;
            case 8:
                ((Runnable) this.b).run();
                return;
            case 9:
                ((i99) this.b).y.c();
                return;
            case 10:
                rb9 rb9Var = (rb9) this.b;
                View view = rb9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (rb9Var.h1()) {
                    rb9Var.invalidate();
                    return;
                }
                return;
            case 11:
                uh9 uh9Var = (uh9) this.b;
                if (!uh9Var.x) {
                    uh9Var.w.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((co9) this.b).w = null;
                return;
            case 13:
                qs9 qs9Var = (qs9) this.b;
                if (qs9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) qs9Var.getParent()).removeView(qs9Var);
                    return;
                }
                return;
            case 14:
                yy9 yy9Var = (yy9) this.b;
                if (yy9Var.s != null) {
                    yy9Var.j();
                    yy9Var.s.invalidate();
                    yy9Var.e.invalidate();
                    yy9Var.invalidate();
                    yy9Var.s = null;
                    return;
                }
                return;
            case 15:
                ((dz9) this.b).d = false;
                return;
            case 16:
                ((l1a) this.b).S0.setVisibility(8);
                return;
            case 17:
                ((x1a) this.b).d.c0.n0 = 1.0f;
                return;
            case 18:
                SecretMediaViewer secretMediaViewer = ((x1a) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 19:
                q5a q5aVar = ((g4a) this.b).e;
                q5aVar.W0.I = 0.0f;
                q5aVar.W0 = null;
                q5aVar.l0.invalidate();
                return;
            case 20:
                cm5.a();
                q5a q5aVar2 = (q5a) this.b;
                n4a n4aVar = q5aVar2.l0;
                n4a n4aVar2 = q5aVar2.l0;
                n4aVar.setLayerType(0, null);
                h4a h4aVar = q5aVar2.j0;
                h4aVar.setLayerType(0, null);
                q5aVar2.i0.setLayerType(0, null);
                q5aVar2.f0.setLayerType(0, null);
                b72 b72Var = q5aVar2.r0;
                if (b72Var != null) {
                    b72Var.setLayerType(0, null);
                }
                View view2 = q5aVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                h4aVar.a();
                q5aVar2.h0.m(false);
                ws7.e().k(102, 512);
                q5aVar2.b2.e();
                pm.h3(new ns7(ws7.e(), (byte) 3));
                q5aVar2.f();
                q5aVar2.D(1.0f);
                for (int i2 = 0; i2 < n4aVar2.getChildCount(); i2++) {
                    View childAt = n4aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = q5aVar2.h0.b.getChildCount();
                    x04 x04Var = q5aVar2.h0;
                    if (i < childCount) {
                        View childAt2 = x04Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        x04Var.b.invalidate();
                        q5aVar2.o0.invalidate();
                        n4aVar2.invalidate();
                        return;
                    }
                }
            case 21:
                ((e7a) this.b).Q = null;
                return;
            case 22:
                n7a n7aVar = (n7a) this.b;
                n7aVar.x = null;
                n7aVar.r = 1.0f;
                n7aVar.invalidate();
                return;
            case 23:
                sba sbaVar = (sba) this.b;
                if (animator == sbaVar.h) {
                    sbaVar.h = null;
                    return;
                }
                return;
            case 24:
                ((qha) this.b).f = null;
                return;
            case 25:
                yi8 yi8Var = (yi8) this.b;
                if (yi8Var.getParent() != null) {
                    ((ViewGroup) yi8Var.getParent()).removeView(yi8Var);
                    return;
                }
                return;
            case 26:
                ika ikaVar = (ika) this.b;
                zm4 zm4Var = ikaVar.c;
                zm4Var.setAlpha(1.0f);
                cc9.w0(zm4Var);
                ikaVar.a.removeView(zm4Var);
                return;
            case 27:
                ula ulaVar = (ula) this.b;
                AnimatorSet animatorSet = ulaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ulaVar.h = null;
                    return;
                }
                return;
            case 28:
                wla wlaVar = (wla) this.b;
                wlaVar.n.P0 = true;
                wlaVar.invalidate();
                return;
            default:
                apa apaVar = (apa) this.b;
                if (apaVar.f == animator) {
                    apaVar.f = null;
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
                ((xw8) obj).setVisibility(0);
                return;
            case 15:
                dz9 dz9Var = (dz9) obj;
                dz9Var.d = true;
                if (dz9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) dz9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public bt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
