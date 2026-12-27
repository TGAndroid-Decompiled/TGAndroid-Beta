package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class d79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public d79(Object obj, byte b) {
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
                ((e79) obj).G.a.invalidate();
                return;
            case 1:
                c99 c99Var = (c99) obj;
                float[] fArr = c99Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                c99Var.J = animatedFraction;
                c99Var.e(true, an.W1(animatedFraction, fArr));
                return;
            case 2:
                e99 e99Var = (e99) obj;
                float W1 = an.W1(valueAnimator.getAnimatedFraction(), e99Var.e);
                ProfileActivity profileActivity = e99Var.n;
                u4b u4bVar = profileActivity.X0;
                if (u4bVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - W1;
                    u4bVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                e99Var.setScaleX(W1);
                e99Var.setScaleY(W1);
                e99Var.setAlpha(W1);
                return;
            case 3:
                ga9 ga9Var = (ga9) obj;
                ga9Var.L.E = an.V1(ga9Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 4:
                tc9 tc9Var = (tc9) obj;
                tc9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc9Var.c();
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                n79 n79Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                n79Var.V = floatValue;
                n79Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                df9 df9Var = (df9) obj;
                df9Var.H = an.W1(valueAnimator.getAnimatedFraction(), df9Var.I);
                df9Var.h.setTextColor(gr2.f(df9Var.H, ord.v0(null, ord.t6, false), ord.v0(null, ord.k6, false)));
                return;
            case 7:
                zg9 zg9Var = (zg9) obj;
                zg9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg9Var.invalidate();
                return;
            case 8:
                ((hh9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                tk9 tk9Var = (tk9) obj;
                tk9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tk9Var.invalidate();
                return;
            case 10:
                dl9 dl9Var = (dl9) obj;
                dl9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl9Var.e.setAlpha(floatValue2);
                dl9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 11:
                vl9 vl9Var = (vl9) obj;
                vl9Var.F0 = ((Float) vl9Var.C0.getAnimatedValue()).floatValue();
                pga pgaVar = vl9Var.W;
                if (pgaVar != null) {
                    pgaVar.invalidate();
                }
                vl9Var.invalidate();
                return;
            case 12:
                ba3 ba3Var = (ba3) obj;
                ba3Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ba3Var.setScaleX(floatValue3);
                ba3Var.setScaleY(floatValue3);
                ((vl9) ba3Var.c).W.invalidate();
                return;
            case 13:
                ((gy2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 14:
                tl9 tl9Var = (tl9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl9Var.M = floatValue4;
                sl9 sl9Var = tl9Var.b;
                if (tl9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                sl9Var.setScaleY(floatValue4 * f);
                float f4 = tl9Var.M;
                if (tl9Var.x) {
                    f2 = 0.76f;
                }
                sl9Var.setScaleX(f4 * f2);
                return;
            case 15:
                js9 js9Var = (js9) obj;
                js9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                js9Var.invalidateSelf();
                return;
            case 16:
                r0a r0aVar = (r0a) obj;
                r0aVar.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r0aVar.requestLayout();
                r0aVar.invalidate();
                return;
            case 17:
                j1a j1aVar = (j1a) obj;
                j1aVar.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j1aVar.t.run();
                return;
            case 18:
                z1a z1aVar = (z1a) obj;
                z1aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = z1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                ro3 ro3Var = (ro3) obj;
                ro3Var.getClass();
                ro3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ro3Var.g();
                return;
            case 20:
                d6a d6aVar = (d6a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d6aVar.I = floatValue5;
                c6a c6aVar = d6aVar.a;
                c6aVar.setScaleX(1.0f - floatValue5);
                c6aVar.setScaleY(1.0f - d6aVar.I);
                d6aVar.invalidate();
                return;
            case 21:
                ((x8a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ica icaVar = (ica) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icaVar.r = floatValue6;
                icaVar.H.setScaleX(an.V1(0.8f, 1.0f, floatValue6));
                icaVar.H.setScaleY(an.V1(0.8f, 1.0f, icaVar.r));
                icaVar.H.setAlpha(icaVar.r);
                icaVar.s.invalidate();
                icaVar.w.invalidate();
                return;
            case 23:
                tca tcaVar = (tca) obj;
                tcaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tcaVar.j();
                return;
            case 24:
                ((tca) ((ft8) obj).b).invalidate();
                return;
            case 25:
                ((yca) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                mea meaVar = (mea) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                meaVar.J = floatValue7;
                meaVar.setShown(floatValue7);
                meaVar.b(false);
                return;
            case 27:
                SecretMediaViewer secretMediaViewer = ((xfa) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((xfa) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            default:
                ((SecretMediaViewer) ((ft8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
