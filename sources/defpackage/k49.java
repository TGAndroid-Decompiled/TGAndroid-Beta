package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class k49 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public k49(cza czaVar, go9 go9Var) {
        this.a = (byte) 24;
        this.b = czaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 25:
                b1b b1bVar = (b1b) this.b;
                AnimatorSet animatorSet = b1bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b1bVar.h = null;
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
        boolean z;
        int i = 0;
        switch (this.a) {
            case 0:
                b6d b6dVar = (b6d) this.b;
                if (!b6dVar.a) {
                    b6dVar.c0.w.W = true;
                    b6dVar.c0.w.invalidate();
                    return;
                }
                return;
            case 1:
                ((x69) this.b).b.h6 = null;
                return;
            case 2:
                i89 i89Var = (i89) this.b;
                if (!i89Var.I) {
                    i89Var.setVisibility(8);
                    return;
                }
                return;
            case 3:
                sb9 sb9Var = (sb9) this.b;
                if (animator.equals(sb9Var.d)) {
                    sb9Var.d = null;
                    return;
                }
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                t69 t69Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                t69Var.V = 1.0f;
                t69Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 5:
                ((ye9) this.b).b();
                return;
            case 6:
                ((jk9) this.b).h.setVisibility(8);
                return;
            case 7:
                ((Runnable) this.b).run();
                return;
            case 8:
                ((il9) this.b).y.c();
                return;
            case 9:
                un9 un9Var = (un9) this.b;
                View view = un9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (un9Var.h1()) {
                    un9Var.invalidate();
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((p0a) this.b).w = null;
                return;
            case 11:
                l5a l5aVar = (l5a) this.b;
                if (l5aVar.getParent() instanceof ViewGroup) {
                    ((ViewGroup) l5aVar.getParent()).removeView(l5aVar);
                    return;
                }
                return;
            case 12:
                bca bcaVar = (bca) this.b;
                if (bcaVar.s != null) {
                    bcaVar.j();
                    bcaVar.s.invalidate();
                    bcaVar.e.invalidate();
                    bcaVar.invalidate();
                    bcaVar.s = null;
                    return;
                }
                return;
            case 13:
                ((gca) this.b).d = false;
                return;
            case 14:
                ((sea) this.b).S0.setVisibility(8);
                return;
            case 15:
                ((ffa) this.b).d.c0.n0 = 1.0f;
                return;
            case 16:
                SecretMediaViewer secretMediaViewer = ((ffa) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 17:
                xia xiaVar = ((nha) this.b).e;
                xiaVar.W0.I = 0.0f;
                xiaVar.W0 = null;
                xiaVar.l0.invalidate();
                return;
            case 18:
                yu5.a();
                xia xiaVar2 = (xia) this.b;
                uha uhaVar = xiaVar2.l0;
                uha uhaVar2 = xiaVar2.l0;
                uhaVar.setLayerType(0, null);
                oha ohaVar = xiaVar2.j0;
                ohaVar.setLayerType(0, null);
                xiaVar2.i0.setLayerType(0, null);
                xiaVar2.f0.setLayerType(0, null);
                la2 la2Var = xiaVar2.r0;
                if (la2Var != null) {
                    la2Var.setLayerType(0, null);
                }
                View view2 = xiaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                ohaVar.a();
                xiaVar2.h0.m(false);
                v28.e().k(102, 512);
                xiaVar2.b2.e();
                cn.g3(new m28(v28.e(), (byte) 3));
                xiaVar2.f();
                xiaVar2.D(1.0f);
                for (int i2 = 0; i2 < uhaVar2.getChildCount(); i2++) {
                    View childAt = uhaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = xiaVar2.h0.b.getChildCount();
                    y54 y54Var = xiaVar2.h0;
                    if (i < childCount) {
                        View childAt2 = y54Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        y54Var.b.invalidate();
                        xiaVar2.o0.invalidate();
                        uhaVar2.invalidate();
                        return;
                    }
                }
            case 19:
                ((tka) this.b).Q = null;
                return;
            case 20:
                ela elaVar = (ela) this.b;
                elaVar.x = null;
                elaVar.r = 1.0f;
                elaVar.invalidate();
                return;
            case 21:
                qpa qpaVar = (qpa) this.b;
                if (animator == qpaVar.h) {
                    qpaVar.h = null;
                    return;
                }
                return;
            case 22:
                ((xva) this.b).f = null;
                return;
            case 23:
                s79 s79Var = (s79) this.b;
                if (s79Var.getParent() != null) {
                    ((ViewGroup) s79Var.getParent()).removeView(s79Var);
                    return;
                }
                return;
            case 24:
                cza czaVar = (cza) this.b;
                nt4 nt4Var = czaVar.c;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                czaVar.a.removeView(nt4Var);
                return;
            case 25:
                b1b b1bVar = (b1b) this.b;
                AnimatorSet animatorSet = b1bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b1bVar.h = null;
                    return;
                }
                return;
            case 26:
                d1b d1bVar = (d1b) this.b;
                d1bVar.n.P0 = true;
                d1bVar.invalidate();
                return;
            case 27:
                g4b g4bVar = (g4b) this.b;
                if (g4bVar.f == animator) {
                    g4bVar.f = null;
                    return;
                }
                return;
            case 28:
                z7b z7bVar = (z7b) this.b;
                Stack stack = z7bVar.c;
                Iterator it = z7bVar.h.iterator();
                while (it.hasNext()) {
                    v7b v7bVar = (v7b) it.next();
                    if (stack.size() < z7bVar.d) {
                        stack.push(v7bVar);
                    }
                    it.remove();
                }
                Runnable runnable = z7bVar.q;
                if (runnable != null) {
                    runnable.run();
                    z7bVar.q = null;
                }
                z7bVar.r = null;
                z7bVar.invalidateSelf();
                return;
            default:
                gcb gcbVar = (gcb) this.b;
                gcbVar.I = 1.0f;
                gcbVar.J = -1;
                fcb fcbVar = gcbVar.L;
                if (fcbVar != null && (z = fcbVar.l) && z) {
                    fcbVar.l = false;
                    fcbVar.b();
                }
                gcbVar.K = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((i89) obj).setVisibility(0);
                return;
            case 13:
                gca gcaVar = (gca) obj;
                gcaVar.d = true;
                if (gcaVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) gcaVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public k49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
