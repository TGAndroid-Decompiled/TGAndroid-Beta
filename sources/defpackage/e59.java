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
public final class e59 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public e59(uza uzaVar, ap9 ap9Var) {
        this.a = (byte) 25;
        this.b = uzaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 26:
                t1b t1bVar = (t1b) this.b;
                AnimatorSet animatorSet = t1bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t1bVar.h = null;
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
                sqe sqeVar = (sqe) this.b;
                if (!sqeVar.a) {
                    sqeVar.c0.w.W = true;
                    sqeVar.c0.w.invalidate();
                    return;
                }
                return;
            case 1:
                ((r79) this.b).b.h6 = null;
                return;
            case 2:
                c99 c99Var = (c99) this.b;
                if (!c99Var.I) {
                    c99Var.setVisibility(8);
                    return;
                }
                return;
            case 3:
                nc9 nc9Var = (nc9) this.b;
                if (animator.equals(nc9Var.d)) {
                    nc9Var.d = null;
                    return;
                }
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                n79 n79Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                n79Var.V = 1.0f;
                n79Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 5:
                ((uf9) this.b).b();
                return;
            case 6:
                ((dl9) this.b).h.setVisibility(8);
                return;
            case 7:
                ((Runnable) this.b).run();
                return;
            case 8:
                ((cm9) this.b).y.c();
                return;
            case 9:
                oo9 oo9Var = (oo9) this.b;
                View view = oo9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (oo9Var.h1()) {
                    oo9Var.invalidate();
                    return;
                }
                return;
            case 10:
                uu9 uu9Var = (uu9) this.b;
                if (!uu9Var.x) {
                    uu9Var.w.setVisibility(8);
                    return;
                }
                return;
            case 11:
                super.onAnimationEnd(animator);
                ((j1a) this.b).w = null;
                return;
            case 12:
                d6a d6aVar = (d6a) this.b;
                if (d6aVar.getParent() instanceof ViewGroup) {
                    ((ViewGroup) d6aVar.getParent()).removeView(d6aVar);
                    return;
                }
                return;
            case 13:
                tca tcaVar = (tca) this.b;
                if (tcaVar.s != null) {
                    tcaVar.j();
                    tcaVar.s.invalidate();
                    tcaVar.e.invalidate();
                    tcaVar.invalidate();
                    tcaVar.s = null;
                    return;
                }
                return;
            case 14:
                ((yca) this.b).d = false;
                return;
            case 15:
                ((kfa) this.b).S0.setVisibility(8);
                return;
            case 16:
                ((xfa) this.b).d.c0.n0 = 1.0f;
                return;
            case 17:
                SecretMediaViewer secretMediaViewer = ((xfa) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 18:
                pja pjaVar = ((gia) this.b).e;
                pjaVar.W0.I = 0.0f;
                pjaVar.W0 = null;
                pjaVar.l0.invalidate();
                return;
            case 19:
                tu5.a();
                pja pjaVar2 = (pja) this.b;
                nia niaVar = pjaVar2.l0;
                nia niaVar2 = pjaVar2.l0;
                niaVar.setLayerType(0, null);
                hia hiaVar = pjaVar2.j0;
                hiaVar.setLayerType(0, null);
                pjaVar2.i0.setLayerType(0, null);
                pjaVar2.f0.setLayerType(0, null);
                ga2 ga2Var = pjaVar2.r0;
                if (ga2Var != null) {
                    ga2Var.setLayerType(0, null);
                }
                View view2 = pjaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                hiaVar.a();
                pjaVar2.h0.m(false);
                e38.e().k(102, 512);
                pjaVar2.b2.e();
                an.h3(new v28(e38.e(), (byte) 3));
                pjaVar2.f();
                pjaVar2.D(1.0f);
                for (int i2 = 0; i2 < niaVar2.getChildCount(); i2++) {
                    View childAt = niaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = pjaVar2.h0.b.getChildCount();
                    u54 u54Var = pjaVar2.h0;
                    if (i < childCount) {
                        View childAt2 = u54Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        u54Var.b.invalidate();
                        pjaVar2.o0.invalidate();
                        niaVar2.invalidate();
                        return;
                    }
                }
            case 20:
                ((mla) this.b).Q = null;
                return;
            case 21:
                wla wlaVar = (wla) this.b;
                wlaVar.x = null;
                wlaVar.r = 1.0f;
                wlaVar.invalidate();
                return;
            case 22:
                iqa iqaVar = (iqa) this.b;
                if (animator == iqaVar.h) {
                    iqaVar.h = null;
                    return;
                }
                return;
            case 23:
                ((pwa) this.b).f = null;
                return;
            case 24:
                k79 k79Var = (k79) this.b;
                if (k79Var.getParent() != null) {
                    ((ViewGroup) k79Var.getParent()).removeView(k79Var);
                    return;
                }
                return;
            case 25:
                uza uzaVar = (uza) this.b;
                it4 it4Var = uzaVar.c;
                it4Var.setAlpha(1.0f);
                ap9.w0(it4Var);
                uzaVar.a.removeView(it4Var);
                return;
            case 26:
                t1b t1bVar = (t1b) this.b;
                AnimatorSet animatorSet = t1bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t1bVar.h = null;
                    return;
                }
                return;
            case 27:
                v1b v1bVar = (v1b) this.b;
                v1bVar.n.P0 = true;
                v1bVar.invalidate();
                return;
            case 28:
                y4b y4bVar = (y4b) this.b;
                if (y4bVar.f == animator) {
                    y4bVar.f = null;
                    return;
                }
                return;
            default:
                r8b r8bVar = (r8b) this.b;
                Stack stack = r8bVar.c;
                Iterator it = r8bVar.h.iterator();
                while (it.hasNext()) {
                    n8b n8bVar = (n8b) it.next();
                    if (stack.size() < r8bVar.d) {
                        stack.push(n8bVar);
                    }
                    it.remove();
                }
                Runnable runnable = r8bVar.q;
                if (runnable != null) {
                    runnable.run();
                    r8bVar.q = null;
                }
                r8bVar.r = null;
                r8bVar.invalidateSelf();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((c99) obj).setVisibility(0);
                return;
            case 14:
                yca ycaVar = (yca) obj;
                ycaVar.d = true;
                if (ycaVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) ycaVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public e59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
