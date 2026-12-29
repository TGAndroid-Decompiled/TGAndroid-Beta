package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class by8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public by8(wqa wqaVar, nh9 nh9Var) {
        this.a = (byte) 26;
        this.b = wqaVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 27:
                osa osaVar = (osa) this.b;
                AnimatorSet animatorSet = osaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    osaVar.h = null;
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
                cy8 cy8Var = (cy8) this.b;
                if (cy8Var.getParent() != null) {
                    ((ViewGroup) cy8Var.getParent()).removeView(cy8Var);
                    return;
                }
                return;
            case 1:
                flf flfVar = (flf) this.b;
                if (!flfVar.a) {
                    flfVar.c0.w.W = true;
                    flfVar.c0.w.invalidate();
                    return;
                }
                return;
            case 2:
                ((s09) this.b).b.h6 = null;
                return;
            case 3:
                a29 a29Var = (a29) this.b;
                if (!a29Var.I) {
                    a29Var.setVisibility(8);
                    return;
                }
                return;
            case 4:
                j59 j59Var = (j59) this.b;
                if (animator.equals(j59Var.d)) {
                    j59Var.d = null;
                    return;
                }
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                p09 p09Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                p09Var.V = 1.0f;
                p09Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                ((n89) this.b).b();
                return;
            case 7:
                ((vd9) this.b).h.setVisibility(8);
                return;
            case 8:
                ((Runnable) this.b).run();
                return;
            case 9:
                ((te9) this.b).y.c();
                return;
            case 10:
                ch9 ch9Var = (ch9) this.b;
                View view = ch9Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ch9Var.h1()) {
                    ch9Var.invalidate();
                    return;
                }
                return;
            case 11:
                hn9 hn9Var = (hn9) this.b;
                if (!hn9Var.x) {
                    hn9Var.w.setVisibility(8);
                    return;
                }
                return;
            case 12:
                super.onAnimationEnd(animator);
                ((ut9) this.b).w = null;
                return;
            case 13:
                py9 py9Var = (py9) this.b;
                if (py9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) py9Var.getParent()).removeView(py9Var);
                    return;
                }
                return;
            case 14:
                w4a w4aVar = (w4a) this.b;
                if (w4aVar.s != null) {
                    w4aVar.j();
                    w4aVar.s.invalidate();
                    w4aVar.e.invalidate();
                    w4aVar.invalidate();
                    w4aVar.s = null;
                    return;
                }
                return;
            case 15:
                ((b5a) this.b).d = false;
                return;
            case 16:
                ((l7a) this.b).S0.setVisibility(8);
                return;
            case 17:
                ((x7a) this.b).d.c0.n0 = 1.0f;
                return;
            case 18:
                SecretMediaViewer secretMediaViewer = ((x7a) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                return;
            case 19:
                qba qbaVar = ((haa) this.b).e;
                qbaVar.W0.I = 0.0f;
                qbaVar.W0 = null;
                qbaVar.l0.invalidate();
                return;
            case 20:
                gp5.a();
                qba qbaVar2 = (qba) this.b;
                oaa oaaVar = qbaVar2.l0;
                oaa oaaVar2 = qbaVar2.l0;
                oaaVar.setLayerType(0, null);
                iaa iaaVar = qbaVar2.j0;
                iaaVar.setLayerType(0, null);
                qbaVar2.i0.setLayerType(0, null);
                qbaVar2.f0.setLayerType(0, null);
                h82 h82Var = qbaVar2.r0;
                if (h82Var != null) {
                    h82Var.setLayerType(0, null);
                }
                View view2 = qbaVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                iaaVar.a();
                qbaVar2.h0.m(false);
                ex7.e().k(102, 512);
                qbaVar2.b2.e();
                nm.h3(new vw7(ex7.e(), (byte) 3));
                qbaVar2.f();
                qbaVar2.D(1.0f);
                for (int i2 = 0; i2 < oaaVar2.getChildCount(); i2++) {
                    View childAt = oaaVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = qbaVar2.h0.b.getChildCount();
                    r24 r24Var = qbaVar2.h0;
                    if (i < childCount) {
                        View childAt2 = r24Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    } else {
                        r24Var.b.invalidate();
                        qbaVar2.o0.invalidate();
                        oaaVar2.invalidate();
                        return;
                    }
                }
            case 21:
                ((eda) this.b).Q = null;
                return;
            case 22:
                oda odaVar = (oda) this.b;
                odaVar.x = null;
                odaVar.r = 1.0f;
                odaVar.invalidate();
                return;
            case 23:
                zha zhaVar = (zha) this.b;
                if (animator == zhaVar.h) {
                    zhaVar.h = null;
                    return;
                }
                return;
            case 24:
                ((boa) this.b).f = null;
                return;
            case 25:
                sn8 sn8Var = (sn8) this.b;
                if (sn8Var.getParent() != null) {
                    ((ViewGroup) sn8Var.getParent()).removeView(sn8Var);
                    return;
                }
                return;
            case 26:
                wqa wqaVar = (wqa) this.b;
                lp4 lp4Var = wqaVar.c;
                lp4Var.setAlpha(1.0f);
                nh9.w0(lp4Var);
                wqaVar.a.removeView(lp4Var);
                return;
            case 27:
                osa osaVar = (osa) this.b;
                AnimatorSet animatorSet = osaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    osaVar.h = null;
                    return;
                }
                return;
            case 28:
                qsa qsaVar = (qsa) this.b;
                qsaVar.n.P0 = true;
                qsaVar.invalidate();
                return;
            default:
                rva rvaVar = (rva) this.b;
                if (rvaVar.f == animator) {
                    rvaVar.f = null;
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
                ((a29) obj).setVisibility(0);
                return;
            case 15:
                b5a b5aVar = (b5a) obj;
                b5aVar.d = true;
                if (b5aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) b5aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public by8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
