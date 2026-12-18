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
public final class t79 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public t79(lya lyaVar, nn9 nn9Var) {
        this.a = (byte) 22;
        this.b = lyaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                n0b n0bVar = (n0b) this.b;
                AnimatorSet animatorSet = n0bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    n0bVar.h = null;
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
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                u79 u79Var = (u79) obj;
                if (!u79Var.I) {
                    u79Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                za9 za9Var = (za9) obj;
                if (animator.equals(za9Var.d)) {
                    za9Var.d = null;
                    return;
                }
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                d69 d69Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                d69Var.V = 1.0f;
                d69Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                ((fe9) obj).b();
                return;
            case 4:
                ((pj9) obj).h.setVisibility(8);
                return;
            case 5:
                ((Runnable) obj).run();
                return;
            case 6:
                ((ok9) obj).y.c();
                return;
            case 7:
                bn9 bn9Var = (bn9) obj;
                View view = bn9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (bn9Var.g1()) {
                    bn9Var.invalidate();
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((zz9) obj).w = null;
                return;
            case 9:
                x4a x4aVar = (x4a) obj;
                if (x4aVar.getParent() instanceof ViewGroup) {
                    ((ViewGroup) x4aVar.getParent()).removeView(x4aVar);
                    return;
                }
                return;
            case 10:
                nba nbaVar = (nba) obj;
                if (nbaVar.s != null) {
                    nbaVar.j();
                    nbaVar.s.invalidate();
                    nbaVar.e.invalidate();
                    nbaVar.invalidate();
                    nbaVar.s = null;
                    return;
                }
                return;
            case 11:
                ((sba) obj).d = false;
                return;
            case 12:
                ((dea) obj).S0.setVisibility(8);
                return;
            case 13:
                ((pea) obj).d.c0.n0 = 1.0f;
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = ((pea) obj).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 15:
                iia iiaVar = ((yga) obj).e;
                iiaVar.W0.I = 0.0f;
                iiaVar.W0 = null;
                iiaVar.l0.invalidate();
                return;
            case 16:
                vt5.a();
                iia iiaVar2 = (iia) obj;
                fha fhaVar = iiaVar2.l0;
                fha fhaVar2 = iiaVar2.l0;
                fhaVar.setLayerType(0, null);
                zga zgaVar = iiaVar2.j0;
                zgaVar.setLayerType(0, null);
                iiaVar2.i0.setLayerType(0, null);
                iiaVar2.f0.setLayerType(0, null);
                q92 q92Var = iiaVar2.r0;
                if (q92Var != null) {
                    q92Var.setLayerType(0, null);
                }
                View view2 = iiaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                zgaVar.a();
                iiaVar2.h0.m(false);
                v18.e().k(102, 512);
                iiaVar2.b2.e();
                cm.f3(new m18(v18.e(), (byte) 3));
                iiaVar2.f();
                iiaVar2.D(1.0f);
                for (int i2 = 0; i2 < fhaVar2.getChildCount(); i2++) {
                    View childAt = fhaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = iiaVar2.h0.b.getChildCount();
                    t44 t44Var = iiaVar2.h0;
                    if (i < childCount) {
                        View childAt2 = t44Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        t44Var.b.invalidate();
                        iiaVar2.o0.invalidate();
                        fhaVar2.invalidate();
                        return;
                    }
                }
            case 17:
                ((bka) obj).Q = null;
                return;
            case 18:
                mka mkaVar = (mka) obj;
                mkaVar.x = null;
                mkaVar.r = 1.0f;
                mkaVar.invalidate();
                return;
            case 19:
                zoa zoaVar = (zoa) obj;
                if (animator == zoaVar.h) {
                    zoaVar.h = null;
                    return;
                }
                return;
            case 20:
                ((hva) obj).f = null;
                return;
            case 21:
                d79 d79Var = (d79) obj;
                if (d79Var.getParent() != null) {
                    ((ViewGroup) d79Var.getParent()).removeView(d79Var);
                    return;
                }
                return;
            case 22:
                lya lyaVar = (lya) obj;
                js4 js4Var = lyaVar.c;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                lyaVar.a.removeView(js4Var);
                return;
            case 23:
                n0b n0bVar = (n0b) obj;
                AnimatorSet animatorSet = n0bVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    n0bVar.h = null;
                    return;
                }
                return;
            case 24:
                p0b p0bVar = (p0b) obj;
                p0bVar.n.P0 = true;
                p0bVar.invalidate();
                return;
            case 25:
                k3b k3bVar = (k3b) obj;
                if (k3bVar.f == animator) {
                    k3bVar.f = null;
                    return;
                }
                return;
            case 26:
                b7b b7bVar = (b7b) obj;
                Stack stack = b7bVar.c;
                Iterator it = b7bVar.h.iterator();
                while (it.hasNext()) {
                    x6b x6bVar = (x6b) it.next();
                    if (stack.size() < b7bVar.d) {
                        stack.push(x6bVar);
                    }
                    it.remove();
                }
                Runnable runnable = b7bVar.q;
                if (runnable != null) {
                    runnable.run();
                    b7bVar.q = null;
                }
                b7bVar.r = null;
                b7bVar.invalidateSelf();
                return;
            case 27:
                hbb hbbVar = (hbb) obj;
                hbbVar.I = 1.0f;
                hbbVar.J = -1;
                gbb gbbVar = hbbVar.L;
                if (gbbVar != null && (z = gbbVar.l) && z) {
                    gbbVar.l = false;
                    gbbVar.b();
                }
                hbbVar.K = null;
                return;
            case 28:
                ek2 ek2Var = ((tgb) obj).c;
                ek2Var.setScaleX(1.0f);
                ek2Var.setScaleY(1.0f);
                return;
            default:
                ((njb) obj).e0.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u79) obj).setVisibility(0);
                return;
            case 11:
                sba sbaVar = (sba) obj;
                sbaVar.d = true;
                if (sbaVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) sbaVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public t79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
