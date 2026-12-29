package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class h09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public h09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        float f2 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i09) obj).G.a.invalidate();
                return;
            case 1:
                a29 a29Var = (a29) obj;
                float[] fArr = a29Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                a29Var.J = animatedFraction;
                a29Var.e(true, nm.W1(animatedFraction, fArr));
                return;
            case 2:
                b29 b29Var = (b29) obj;
                float W1 = nm.W1(valueAnimator.getAnimatedFraction(), b29Var.e);
                ProfileActivity profileActivity = b29Var.n;
                nva nvaVar = profileActivity.X0;
                if (nvaVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - W1;
                    nvaVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                b29Var.setScaleX(W1);
                b29Var.setScaleY(W1);
                b29Var.setAlpha(W1);
                return;
            case 3:
                d39 d39Var = (d39) obj;
                d39Var.L.E = nm.V1(d39Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 4:
                p59 p59Var = (p59) obj;
                p59Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p59Var.c();
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                p09 p09Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                p09Var.V = floatValue;
                p09Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                w79 w79Var = (w79) obj;
                w79Var.H = nm.W1(valueAnimator.getAnimatedFraction(), w79Var.I);
                w79Var.h.setTextColor(so2.f(w79Var.H, yle.v0(null, yle.t6, false), yle.v0(null, yle.k6, false)));
                return;
            case 7:
                t99 t99Var = (t99) obj;
                t99Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t99Var.invalidate();
                return;
            case 8:
                ((ba9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                ld9 ld9Var = (ld9) obj;
                ld9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld9Var.invalidate();
                return;
            case 10:
                vd9 vd9Var = (vd9) obj;
                vd9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd9Var.e.setAlpha(floatValue2);
                vd9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 11:
                ne9 ne9Var = (ne9) obj;
                ne9Var.F0 = ((Float) ne9Var.C0.getAnimatedValue()).floatValue();
                p8a p8aVar = ne9Var.W;
                if (p8aVar != null) {
                    p8aVar.invalidate();
                }
                ne9Var.invalidate();
                return;
            case 12:
                g73 g73Var = (g73) obj;
                g73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g73Var.setScaleX(floatValue3);
                g73Var.setScaleY(floatValue3);
                ((ne9) g73Var.c).W.invalidate();
                return;
            case 13:
                ((pv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 14:
                le9 le9Var = (le9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le9Var.M = floatValue4;
                ke9 ke9Var = le9Var.b;
                if (le9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ke9Var.setScaleY(floatValue4 * f);
                float f4 = le9Var.M;
                if (le9Var.x) {
                    f2 = 0.76f;
                }
                ke9Var.setScaleX(f4 * f2);
                return;
            case 15:
                xk9 xk9Var = (xk9) obj;
                xk9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk9Var.invalidateSelf();
                return;
            case 16:
                ct9 ct9Var = (ct9) obj;
                ct9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ct9Var.requestLayout();
                ct9Var.invalidate();
                return;
            case 17:
                ut9 ut9Var = (ut9) obj;
                ut9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut9Var.t.run();
                return;
            case 18:
                ku9 ku9Var = (ku9) obj;
                ku9Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ku9Var.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                ul3 ul3Var = (ul3) obj;
                ul3Var.getClass();
                ul3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3Var.g();
                return;
            case 20:
                py9 py9Var = (py9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                py9Var.I = floatValue5;
                oy9 oy9Var = py9Var.a;
                oy9Var.setScaleX(1.0f - floatValue5);
                oy9Var.setScaleY(1.0f - py9Var.I);
                py9Var.invalidate();
                return;
            case 21:
                ((c1a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                l4a l4aVar = (l4a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4aVar.r = floatValue6;
                l4aVar.H.setScaleX(nm.V1(0.8f, 1.0f, floatValue6));
                l4aVar.H.setScaleY(nm.V1(0.8f, 1.0f, l4aVar.r));
                l4aVar.H.setAlpha(l4aVar.r);
                l4aVar.s.invalidate();
                l4aVar.w.invalidate();
                return;
            case 23:
                w4a w4aVar = (w4a) obj;
                w4aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4aVar.j();
                return;
            case 24:
                ((w4a) ((nm8) obj).b).invalidate();
                return;
            case 25:
                ((b5a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                m6a m6aVar = (m6a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m6aVar.J = floatValue7;
                m6aVar.setShown(floatValue7);
                m6aVar.b(false);
                return;
            case 27:
                SecretMediaViewer secretMediaViewer = ((x7a) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((x7a) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            default:
                ((SecretMediaViewer) ((nm8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
