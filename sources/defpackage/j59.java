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
public final class j59 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public j59(c0b c0bVar, gp9 gp9Var) {
        this.a = (byte) 24;
        this.b = c0bVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 25:
                b2b b2bVar = (b2b) this.b;
                AnimatorSet animatorSet = b2bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b2bVar.h = null;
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
                l7d l7dVar = (l7d) this.b;
                if (!l7dVar.a) {
                    l7dVar.c0.w.W = true;
                    l7dVar.c0.w.invalidate();
                    return;
                }
                return;
            case 1:
                ((u79) this.b).b.h6 = null;
                return;
            case 2:
                g99 g99Var = (g99) this.b;
                if (!g99Var.I) {
                    g99Var.setVisibility(8);
                    return;
                }
                return;
            case 3:
                rc9 rc9Var = (rc9) this.b;
                if (animator.equals(rc9Var.d)) {
                    rc9Var.d = null;
                    return;
                }
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                q79 q79Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                q79Var.V = 1.0f;
                q79Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 5:
                ((xf9) this.b).b();
                return;
            case 6:
                ((jl9) this.b).h.setVisibility(8);
                return;
            case 7:
                ((Runnable) this.b).run();
                return;
            case 8:
                ((im9) this.b).y.c();
                return;
            case 9:
                uo9 uo9Var = (uo9) this.b;
                View view = uo9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (uo9Var.h1()) {
                    uo9Var.invalidate();
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                ((q1a) this.b).w = null;
                return;
            case 11:
                m6a m6aVar = (m6a) this.b;
                if (m6aVar.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m6aVar.getParent()).removeView(m6aVar);
                    return;
                }
                return;
            case 12:
                bda bdaVar = (bda) this.b;
                if (bdaVar.s != null) {
                    bdaVar.j();
                    bdaVar.s.invalidate();
                    bdaVar.e.invalidate();
                    bdaVar.invalidate();
                    bdaVar.s = null;
                    return;
                }
                return;
            case 13:
                ((gda) this.b).d = false;
                return;
            case 14:
                ((sfa) this.b).S0.setVisibility(8);
                return;
            case 15:
                ((fga) this.b).d.c0.n0 = 1.0f;
                return;
            case 16:
                SecretMediaViewer secretMediaViewer = ((fga) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 17:
                xja xjaVar = ((oia) this.b).e;
                xjaVar.W0.I = 0.0f;
                xjaVar.W0 = null;
                xjaVar.l0.invalidate();
                return;
            case 18:
                cv5.a();
                xja xjaVar2 = (xja) this.b;
                via viaVar = xjaVar2.l0;
                via viaVar2 = xjaVar2.l0;
                viaVar.setLayerType(0, null);
                pia piaVar = xjaVar2.j0;
                piaVar.setLayerType(0, null);
                xjaVar2.i0.setLayerType(0, null);
                xjaVar2.f0.setLayerType(0, null);
                na2 na2Var = xjaVar2.r0;
                if (na2Var != null) {
                    na2Var.setLayerType(0, null);
                }
                View view2 = xjaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                piaVar.a();
                xjaVar2.h0.m(false);
                j38.e().k(102, 512);
                xjaVar2.b2.e();
                cn.g3(new a38(j38.e(), (byte) 3));
                xjaVar2.f();
                xjaVar2.D(1.0f);
                for (int i2 = 0; i2 < viaVar2.getChildCount(); i2++) {
                    View childAt = viaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = xjaVar2.h0.b.getChildCount();
                    a64 a64Var = xjaVar2.h0;
                    if (i < childCount) {
                        View childAt2 = a64Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        a64Var.b.invalidate();
                        xjaVar2.o0.invalidate();
                        viaVar2.invalidate();
                        return;
                    }
                }
            case 19:
                ((ula) this.b).Q = null;
                return;
            case 20:
                ema emaVar = (ema) this.b;
                emaVar.x = null;
                emaVar.r = 1.0f;
                emaVar.invalidate();
                return;
            case 21:
                qqa qqaVar = (qqa) this.b;
                if (animator == qqaVar.h) {
                    qqaVar.h = null;
                    return;
                }
                return;
            case 22:
                ((xwa) this.b).f = null;
                return;
            case 23:
                p89 p89Var = (p89) this.b;
                if (p89Var.getParent() != null) {
                    ((ViewGroup) p89Var.getParent()).removeView(p89Var);
                    return;
                }
                return;
            case 24:
                c0b c0bVar = (c0b) this.b;
                pt4 pt4Var = c0bVar.c;
                pt4Var.setAlpha(1.0f);
                gp9.w0(pt4Var);
                c0bVar.a.removeView(pt4Var);
                return;
            case 25:
                b2b b2bVar = (b2b) this.b;
                AnimatorSet animatorSet = b2bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b2bVar.h = null;
                    return;
                }
                return;
            case 26:
                d2b d2bVar = (d2b) this.b;
                d2bVar.n.P0 = true;
                d2bVar.invalidate();
                return;
            case 27:
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.f == animator) {
                    g5bVar.f = null;
                    return;
                }
                return;
            case 28:
                y8b y8bVar = (y8b) this.b;
                Stack stack = y8bVar.c;
                Iterator it = y8bVar.h.iterator();
                while (it.hasNext()) {
                    u8b u8bVar = (u8b) it.next();
                    if (stack.size() < y8bVar.d) {
                        stack.push(u8bVar);
                    }
                    it.remove();
                }
                Runnable runnable = y8bVar.q;
                if (runnable != null) {
                    runnable.run();
                    y8bVar.q = null;
                }
                y8bVar.r = null;
                y8bVar.invalidateSelf();
                return;
            default:
                fdb fdbVar = (fdb) this.b;
                fdbVar.I = 1.0f;
                fdbVar.J = -1;
                edb edbVar = fdbVar.L;
                if (edbVar != null && (z = edbVar.l) && z) {
                    edbVar.l = false;
                    edbVar.b();
                }
                fdbVar.K = null;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((g99) obj).setVisibility(0);
                return;
            case 13:
                gda gdaVar = (gda) obj;
                gdaVar.d = true;
                if (gdaVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) gdaVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public j59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
