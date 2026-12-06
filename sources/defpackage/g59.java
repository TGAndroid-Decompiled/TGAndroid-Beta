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
public final class g59 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public g59(qoa qoaVar, pe9 pe9Var) {
        this.a = (byte) 19;
        this.b = qoaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 20:
                pqa pqaVar = (pqa) this.b;
                AnimatorSet animatorSet = pqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pqaVar.h = null;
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
                ((i59) obj).b();
                return;
            case 1:
                ((pa9) obj).h.setVisibility(8);
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            case 3:
                ((pb9) obj).y.c();
                return;
            case 4:
                ce9 ce9Var = (ce9) obj;
                View view = ce9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ce9Var.g1()) {
                    ce9Var.invalidate();
                    return;
                }
                return;
            case 5:
                super.onAnimationEnd(animator);
                ((dr9) obj).w = null;
                return;
            case 6:
                qv9 qv9Var = (qv9) obj;
                if (qv9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) qv9Var.getParent()).removeView(qv9Var);
                    return;
                }
                return;
            case 7:
                z1a z1aVar = (z1a) obj;
                if (z1aVar.s != null) {
                    z1aVar.j();
                    z1aVar.s.invalidate();
                    z1aVar.e.invalidate();
                    z1aVar.invalidate();
                    z1aVar.s = null;
                    return;
                }
                return;
            case 8:
                ((e2a) obj).d = false;
                return;
            case 9:
                ((q4a) obj).P0.setVisibility(8);
                return;
            case 10:
                ((d5a) obj).d.Z.k0 = 1.0f;
                return;
            case 11:
                SecretMediaViewer secretMediaViewer = ((d5a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 12:
                r8a r8aVar = ((h7a) obj).e;
                r8aVar.T0.H = 0.0f;
                r8aVar.T0 = null;
                r8aVar.i0.invalidate();
                return;
            case 13:
                an5.a();
                r8a r8aVar2 = (r8a) obj;
                o7a o7aVar = r8aVar2.i0;
                o7a o7aVar2 = r8aVar2.i0;
                o7aVar.setLayerType(0, null);
                i7a i7aVar = r8aVar2.g0;
                i7aVar.setLayerType(0, null);
                r8aVar2.f0.setLayerType(0, null);
                r8aVar2.c0.setLayerType(0, null);
                m82 m82Var = r8aVar2.o0;
                if (m82Var != null) {
                    m82Var.setLayerType(0, null);
                }
                View view2 = r8aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                i7aVar.a();
                r8aVar2.e0.m(false);
                yt7.e().k(102, 512);
                r8aVar2.Y1.e();
                ul.e3(new pt7(yt7.e(), (byte) 3));
                r8aVar2.f();
                r8aVar2.E(1.0f);
                for (int i2 = 0; i2 < o7aVar2.getChildCount(); i2++) {
                    View childAt = o7aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = r8aVar2.e0.b.getChildCount();
                    f14 f14Var = r8aVar2.e0;
                    if (i < childCount) {
                        View childAt2 = f14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        f14Var.b.invalidate();
                        r8aVar2.l0.invalidate();
                        o7aVar2.invalidate();
                        return;
                    }
                }
            case 14:
                ((kaa) obj).N = null;
                return;
            case 15:
                uaa uaaVar = (uaa) obj;
                uaaVar.x = null;
                uaaVar.r = 1.0f;
                uaaVar.invalidate();
                return;
            case 16:
                hfa hfaVar = (hfa) obj;
                if (animator == hfaVar.h) {
                    hfaVar.h = null;
                    return;
                }
                return;
            case 17:
                ((ela) obj).f = null;
                return;
            case 18:
                gy8 gy8Var = (gy8) obj;
                if (gy8Var.getParent() != null) {
                    ((ViewGroup) gy8Var.getParent()).removeView(gy8Var);
                    return;
                }
                return;
            case 19:
                qoa qoaVar = (qoa) obj;
                wn4 wn4Var = qoaVar.c;
                wn4Var.setAlpha(1.0f);
                pe9.w0(wn4Var);
                qoaVar.a.removeView(wn4Var);
                return;
            case 20:
                pqa pqaVar = (pqa) obj;
                AnimatorSet animatorSet = pqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pqaVar.h = null;
                    return;
                }
                return;
            case 21:
                sqa sqaVar = (sqa) obj;
                sqaVar.n.P0 = true;
                sqaVar.invalidate();
                return;
            case 22:
                lta ltaVar = (lta) obj;
                if (ltaVar.f == animator) {
                    ltaVar.f = null;
                    return;
                }
                return;
            case 23:
                axa axaVar = (axa) obj;
                Stack stack = axaVar.c;
                Iterator it = axaVar.h.iterator();
                while (it.hasNext()) {
                    wwa wwaVar = (wwa) it.next();
                    if (stack.size() < axaVar.d) {
                        stack.push(wwaVar);
                    }
                    it.remove();
                }
                Runnable runnable = axaVar.q;
                if (runnable != null) {
                    runnable.run();
                    axaVar.q = null;
                }
                axaVar.r = null;
                axaVar.invalidateSelf();
                return;
            case 24:
                f1b f1bVar = (f1b) obj;
                f1bVar.F = 1.0f;
                f1bVar.G = -1;
                e1b e1bVar = f1bVar.I;
                if (e1bVar != null && (z = e1bVar.l) && z) {
                    e1bVar.l = false;
                    e1bVar.b();
                }
                f1bVar.H = null;
                return;
            case 25:
                li2 li2Var = ((p6b) obj).c;
                li2Var.setScaleX(1.0f);
                li2Var.setScaleY(1.0f);
                return;
            case 26:
                ((l9b) obj).b0.setVisibility(8);
                return;
            case 27:
                jab jabVar = (jab) obj;
                jab.G1(jabVar, ((Float) jabVar.y3.getAnimatedValue()).floatValue());
                jabVar.y3 = null;
                return;
            case 28:
                icb icbVar = (icb) obj;
                icbVar.s1.setVisibility(8);
                icbVar.v1.setImageDrawable(null);
                return;
            default:
                int i3 = 0;
                while (true) {
                    r75[] r75VarArr = (r75[]) obj;
                    if (i3 < r75VarArr.length) {
                        r75 r75Var = r75VarArr[i3];
                        if (r75Var != null) {
                            r75Var.c = false;
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                e2a e2aVar = (e2a) this.b;
                e2aVar.d = true;
                if (e2aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) e2aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public g59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
