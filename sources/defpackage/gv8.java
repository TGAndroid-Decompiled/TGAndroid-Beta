package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class gv8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gv8(Object obj, byte b) {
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
                ((hv8) obj).G.a.invalidate();
                return;
            case 1:
                xw8 xw8Var = (xw8) obj;
                float[] fArr = xw8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                xw8Var.J = animatedFraction;
                xw8Var.e(true, pm.W1(animatedFraction, fArr));
                return;
            case 2:
                yw8 yw8Var = (yw8) obj;
                float W1 = pm.W1(valueAnimator.getAnimatedFraction(), yw8Var.e);
                ProfileActivity profileActivity = yw8Var.n;
                woa woaVar = profileActivity.X0;
                if (woaVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - W1;
                    woaVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                yw8Var.setScaleX(W1);
                yw8Var.setScaleY(W1);
                yw8Var.setAlpha(W1);
                return;
            case 3:
                zx8 zx8Var = (zx8) obj;
                zx8Var.L.E = pm.V1(zx8Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 4:
                j09 j09Var = (j09) obj;
                j09Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j09Var.c();
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                ov8 ov8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                ov8Var.V = floatValue;
                ov8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                n29 n29Var = (n29) obj;
                n29Var.H = pm.W1(valueAnimator.getAnimatedFraction(), n29Var.I);
                n29Var.h.setTextColor(en2.f(n29Var.H, ave.v0(null, ave.t6, false), ave.v0(null, ave.k6, false)));
                return;
            case 7:
                l49 l49Var = (l49) obj;
                l49Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l49Var.invalidate();
                return;
            case 8:
                ((t49) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                d89 d89Var = (d89) obj;
                d89Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d89Var.invalidate();
                return;
            case 10:
                k89 k89Var = (k89) obj;
                k89Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k89Var.e.setAlpha(floatValue2);
                k89Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 11:
                c99 c99Var = (c99) obj;
                c99Var.F0 = ((Float) c99Var.C0.getAnimatedValue()).floatValue();
                o2a o2aVar = c99Var.W;
                if (o2aVar != null) {
                    o2aVar.invalidate();
                }
                c99Var.invalidate();
                return;
            case 12:
                q53 q53Var = (q53) obj;
                q53Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q53Var.setScaleX(floatValue3);
                q53Var.setScaleY(floatValue3);
                ((c99) q53Var.c).W.invalidate();
                return;
            case 13:
                ((au2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 14:
                a99 a99Var = (a99) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a99Var.M = floatValue4;
                z89 z89Var = a99Var.b;
                if (a99Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                z89Var.setScaleY(floatValue4 * f);
                float f4 = a99Var.M;
                if (a99Var.x) {
                    f2 = 0.76f;
                }
                z89Var.setScaleX(f4 * f2);
                return;
            case 15:
                mf9 mf9Var = (mf9) obj;
                mf9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf9Var.invalidateSelf();
                return;
            case 16:
                ln9 ln9Var = (ln9) obj;
                ln9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln9Var.requestLayout();
                ln9Var.invalidate();
                return;
            case 17:
                co9 co9Var = (co9) obj;
                co9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                co9Var.t.run();
                return;
            case 18:
                so9 so9Var = (so9) obj;
                so9Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = so9Var.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                ek3 ek3Var = (ek3) obj;
                ek3Var.getClass();
                ek3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek3Var.g();
                return;
            case 20:
                qs9 qs9Var = (qs9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qs9Var.I = floatValue5;
                ps9 ps9Var = qs9Var.a;
                ps9Var.setScaleX(1.0f - floatValue5);
                ps9Var.setScaleY(1.0f - qs9Var.I);
                qs9Var.invalidate();
                return;
            case 21:
                ((dv9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ny9 ny9Var = (ny9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ny9Var.r = floatValue6;
                ny9Var.H.setScaleX(pm.V1(0.8f, 1.0f, floatValue6));
                ny9Var.H.setScaleY(pm.V1(0.8f, 1.0f, ny9Var.r));
                ny9Var.H.setAlpha(ny9Var.r);
                ny9Var.s.invalidate();
                ny9Var.w.invalidate();
                return;
            case 23:
                yy9 yy9Var = (yy9) obj;
                yy9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yy9Var.j();
                return;
            case 24:
                ((yy9) ((sh8) obj).b).invalidate();
                return;
            case 25:
                ((dz9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                n0a n0aVar = (n0a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n0aVar.J = floatValue7;
                n0aVar.setShown(floatValue7);
                n0aVar.b(false);
                return;
            case 27:
                SecretMediaViewer secretMediaViewer = ((x1a) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((x1a) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            default:
                ((SecretMediaViewer) ((sh8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
