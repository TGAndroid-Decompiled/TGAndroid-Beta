package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class py8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public py8(Object obj, byte b) {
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
                ((ry8) obj).G.a.invalidate();
                return;
            case 1:
                j09 j09Var = (j09) obj;
                float[] fArr = j09Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                j09Var.J = animatedFraction;
                j09Var.e(true, nm.W1(animatedFraction, fArr));
                return;
            case 2:
                k09 k09Var = (k09) obj;
                float W1 = nm.W1(valueAnimator.getAnimatedFraction(), k09Var.e);
                ProfileActivity profileActivity = k09Var.n;
                tta ttaVar = profileActivity.X0;
                if (ttaVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - W1;
                    ttaVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                k09Var.setScaleX(W1);
                k09Var.setScaleY(W1);
                k09Var.setAlpha(W1);
                return;
            case 3:
                m19 m19Var = (m19) obj;
                m19Var.L.E = nm.V1(m19Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 4:
                x39 x39Var = (x39) obj;
                x39Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x39Var.c();
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                yy8 yy8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                yy8Var.V = floatValue;
                yy8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                d69 d69Var = (d69) obj;
                d69Var.H = nm.W1(valueAnimator.getAnimatedFraction(), d69Var.I);
                d69Var.h.setTextColor(ro2.f(d69Var.H, aje.v0(null, aje.t6, false), aje.v0(null, aje.k6, false)));
                return;
            case 7:
                y79 y79Var = (y79) obj;
                y79Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y79Var.invalidate();
                return;
            case 8:
                ((i89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                sb9 sb9Var = (sb9) obj;
                sb9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb9Var.invalidate();
                return;
            case 10:
                dc9 dc9Var = (dc9) obj;
                dc9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dc9Var.e.setAlpha(floatValue2);
                dc9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 11:
                vc9 vc9Var = (vc9) obj;
                vc9Var.F0 = ((Float) vc9Var.C0.getAnimatedValue()).floatValue();
                u6a u6aVar = vc9Var.W;
                if (u6aVar != null) {
                    u6aVar.invalidate();
                }
                vc9Var.invalidate();
                return;
            case 12:
                f73 f73Var = (f73) obj;
                f73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f73Var.setScaleX(floatValue3);
                f73Var.setScaleY(floatValue3);
                ((vc9) f73Var.c).W.invalidate();
                return;
            case 13:
                ((ov2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 14:
                tc9 tc9Var = (tc9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc9Var.M = floatValue4;
                sc9 sc9Var = tc9Var.b;
                if (tc9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                sc9Var.setScaleY(floatValue4 * f);
                float f4 = tc9Var.M;
                if (tc9Var.x) {
                    f2 = 0.76f;
                }
                sc9Var.setScaleX(f4 * f2);
                return;
            case 15:
                fj9 fj9Var = (fj9) obj;
                fj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fj9Var.invalidateSelf();
                return;
            case 16:
                jr9 jr9Var = (jr9) obj;
                jr9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jr9Var.requestLayout();
                jr9Var.invalidate();
                return;
            case 17:
                cs9 cs9Var = (cs9) obj;
                cs9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cs9Var.t.run();
                return;
            case 18:
                ss9 ss9Var = (ss9) obj;
                ss9Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ss9Var.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                tl3 tl3Var = (tl3) obj;
                tl3Var.getClass();
                tl3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl3Var.g();
                return;
            case 20:
                vw9 vw9Var = (vw9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vw9Var.I = floatValue5;
                uw9 uw9Var = vw9Var.a;
                uw9Var.setScaleX(1.0f - floatValue5);
                uw9Var.setScaleY(1.0f - vw9Var.I);
                vw9Var.invalidate();
                return;
            case 21:
                ((jz9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                q2a q2aVar = (q2a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q2aVar.r = floatValue6;
                q2aVar.H.setScaleX(nm.V1(0.8f, 1.0f, floatValue6));
                q2aVar.H.setScaleY(nm.V1(0.8f, 1.0f, q2aVar.r));
                q2aVar.H.setAlpha(q2aVar.r);
                q2aVar.s.invalidate();
                q2aVar.w.invalidate();
                return;
            case 23:
                b3a b3aVar = (b3a) obj;
                b3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b3aVar.j();
                return;
            case 24:
                ((b3a) ((vk8) obj).b).invalidate();
                return;
            case 25:
                ((g3a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                r4a r4aVar = (r4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4aVar.J = floatValue7;
                r4aVar.setShown(floatValue7);
                r4aVar.b(false);
                return;
            case 27:
                SecretMediaViewer secretMediaViewer = ((c6a) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((c6a) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            default:
                ((SecretMediaViewer) ((vk8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
