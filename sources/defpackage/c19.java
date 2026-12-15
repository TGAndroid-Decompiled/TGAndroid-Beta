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
public final class c19 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public c19(tqa tqaVar, sg9 sg9Var) {
        this.a = (byte) 22;
        this.b = tqaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                usa usaVar = (usa) this.b;
                AnimatorSet animatorSet = usaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    usaVar.h = null;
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
                d19 d19Var = (d19) obj;
                if (!d19Var.F) {
                    d19Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                h49 h49Var = (h49) obj;
                if (animator.equals(h49Var.d)) {
                    h49Var.d = null;
                    return;
                }
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                kz8 kz8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                kz8Var.S = 1.0f;
                kz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                ((n79) obj).b();
                return;
            case 4:
                ((tc9) obj).h.setVisibility(8);
                return;
            case 5:
                ((Runnable) obj).run();
                return;
            case 6:
                ((td9) obj).y.c();
                return;
            case 7:
                gg9 gg9Var = (gg9) obj;
                View view = gg9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (gg9Var.g1()) {
                    gg9Var.invalidate();
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                ((ct9) obj).w = null;
                return;
            case 9:
                px9 px9Var = (px9) obj;
                if (px9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) px9Var.getParent()).removeView(px9Var);
                    return;
                }
                return;
            case 10:
                x3a x3aVar = (x3a) obj;
                if (x3aVar.s != null) {
                    x3aVar.j();
                    x3aVar.s.invalidate();
                    x3aVar.e.invalidate();
                    x3aVar.invalidate();
                    x3aVar.s = null;
                    return;
                }
                return;
            case 11:
                ((c4a) obj).d = false;
                return;
            case 12:
                ((m6a) obj).P0.setVisibility(8);
                return;
            case 13:
                ((z6a) obj).d.Z.k0 = 1.0f;
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = ((z6a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                return;
            case 15:
                paa paaVar = ((e9a) obj).e;
                paaVar.T0.H = 0.0f;
                paaVar.T0 = null;
                paaVar.i0.invalidate();
                return;
            case 16:
                dp5.a();
                paa paaVar2 = (paa) obj;
                l9a l9aVar = paaVar2.i0;
                l9a l9aVar2 = paaVar2.i0;
                l9aVar.setLayerType(0, null);
                f9a f9aVar = paaVar2.g0;
                f9aVar.setLayerType(0, null);
                paaVar2.f0.setLayerType(0, null);
                paaVar2.c0.setLayerType(0, null);
                n82 n82Var = paaVar2.o0;
                if (n82Var != null) {
                    n82Var.setLayerType(0, null);
                }
                View view2 = paaVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                f9aVar.a();
                paaVar2.e0.m(false);
                uv7.e().k(102, 512);
                paaVar2.Y1.e();
                bm.f3(new lv7(uv7.e(), (byte) 3));
                paaVar2.f();
                paaVar2.E(1.0f);
                for (int i2 = 0; i2 < l9aVar2.getChildCount(); i2++) {
                    View childAt = l9aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = paaVar2.e0.b.getChildCount();
                    y14 y14Var = paaVar2.e0;
                    if (i < childCount) {
                        View childAt2 = y14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        y14Var.b.invalidate();
                        paaVar2.l0.invalidate();
                        l9aVar2.invalidate();
                        return;
                    }
                }
            case 17:
                ((ica) obj).N = null;
                return;
            case 18:
                sca scaVar = (sca) obj;
                scaVar.x = null;
                scaVar.r = 1.0f;
                scaVar.invalidate();
                return;
            case 19:
                fha fhaVar = (fha) obj;
                if (animator == fhaVar.h) {
                    fhaVar.h = null;
                    return;
                }
                return;
            case 20:
                ((jna) obj).f = null;
                return;
            case 21:
                m09 m09Var = (m09) obj;
                if (m09Var.getParent() != null) {
                    ((ViewGroup) m09Var.getParent()).removeView(m09Var);
                    return;
                }
                return;
            case 22:
                tqa tqaVar = (tqa) obj;
                ro4 ro4Var = tqaVar.c;
                ro4Var.setAlpha(1.0f);
                sg9.w0(ro4Var);
                tqaVar.a.removeView(ro4Var);
                return;
            case 23:
                usa usaVar = (usa) obj;
                AnimatorSet animatorSet = usaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    usaVar.h = null;
                    return;
                }
                return;
            case 24:
                wsa wsaVar = (wsa) obj;
                wsaVar.n.P0 = true;
                wsaVar.invalidate();
                return;
            case 25:
                pva pvaVar = (pva) obj;
                if (pvaVar.f == animator) {
                    pvaVar.f = null;
                    return;
                }
                return;
            case 26:
                fza fzaVar = (fza) obj;
                Stack stack = fzaVar.c;
                Iterator it = fzaVar.h.iterator();
                while (it.hasNext()) {
                    bza bzaVar = (bza) it.next();
                    if (stack.size() < fzaVar.d) {
                        stack.push(bzaVar);
                    }
                    it.remove();
                }
                Runnable runnable = fzaVar.q;
                if (runnable != null) {
                    runnable.run();
                    fzaVar.q = null;
                }
                fzaVar.r = null;
                fzaVar.invalidateSelf();
                return;
            case 27:
                n3b n3bVar = (n3b) obj;
                n3bVar.F = 1.0f;
                n3bVar.G = -1;
                m3b m3bVar = n3bVar.I;
                if (m3bVar != null && (z = m3bVar.l) && z) {
                    m3bVar.l = false;
                    m3bVar.b();
                }
                n3bVar.H = null;
                return;
            case 28:
                bj2 bj2Var = ((a9b) obj).c;
                bj2Var.setScaleX(1.0f);
                bj2Var.setScaleY(1.0f);
                return;
            default:
                ((vbb) obj).b0.setVisibility(8);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d19) obj).setVisibility(0);
                return;
            case 11:
                c4a c4aVar = (c4a) obj;
                c4aVar.d = true;
                if (c4aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) c4aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public c19(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
