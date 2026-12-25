package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class j69 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public j69(Object obj, byte b) {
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
                ((k69) obj).G.a.invalidate();
                return;
            case 1:
                i89 i89Var = (i89) obj;
                float[] fArr = i89Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                i89Var.J = animatedFraction;
                i89Var.e(true, cn.W1(animatedFraction, fArr));
                return;
            case 2:
                j89 j89Var = (j89) obj;
                float W1 = cn.W1(valueAnimator.getAnimatedFraction(), j89Var.e);
                ProfileActivity profileActivity = j89Var.n;
                c4b c4bVar = profileActivity.X0;
                if (c4bVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - W1;
                    c4bVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                j89Var.setScaleX(W1);
                j89Var.setScaleY(W1);
                j89Var.setAlpha(W1);
                return;
            case 3:
                l99 l99Var = (l99) obj;
                l99Var.L.E = cn.V1(l99Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 4:
                yb9 yb9Var = (yb9) obj;
                yb9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yb9Var.c();
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                t69 t69Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                t69Var.V = floatValue;
                t69Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 6:
                he9 he9Var = (he9) obj;
                he9Var.H = cn.W1(valueAnimator.getAnimatedFraction(), he9Var.I);
                he9Var.h.setTextColor(mr2.f(he9Var.H, d7c.v0(null, d7c.t6, false), d7c.v0(null, d7c.k6, false)));
                return;
            case 7:
                dg9 dg9Var = (dg9) obj;
                dg9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg9Var.invalidate();
                return;
            case 8:
                ((ng9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                yj9 yj9Var = (yj9) obj;
                yj9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yj9Var.invalidate();
                return;
            case 10:
                jk9 jk9Var = (jk9) obj;
                jk9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jk9Var.e.setAlpha(floatValue2);
                jk9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 11:
                bl9 bl9Var = (bl9) obj;
                bl9Var.F0 = ((Float) bl9Var.C0.getAnimatedValue()).floatValue();
                xfa xfaVar = bl9Var.W;
                if (xfaVar != null) {
                    xfaVar.invalidate();
                }
                bl9Var.invalidate();
                return;
            case 12:
                ia3 ia3Var = (ia3) obj;
                ia3Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ia3Var.setScaleX(floatValue3);
                ia3Var.setScaleY(floatValue3);
                ((bl9) ia3Var.c).W.invalidate();
                return;
            case 13:
                ((my2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 14:
                zk9 zk9Var = (zk9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk9Var.M = floatValue4;
                yk9 yk9Var = zk9Var.b;
                if (zk9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                yk9Var.setScaleY(floatValue4 * f);
                float f4 = zk9Var.M;
                if (zk9Var.x) {
                    f2 = 0.76f;
                }
                yk9Var.setScaleX(f4 * f2);
                return;
            case 15:
                pr9 pr9Var = (pr9) obj;
                pr9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pr9Var.invalidateSelf();
                return;
            case 16:
                xz9 xz9Var = (xz9) obj;
                xz9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz9Var.requestLayout();
                xz9Var.invalidate();
                return;
            case 17:
                p0a p0aVar = (p0a) obj;
                p0aVar.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0aVar.t.run();
                return;
            case 18:
                f1a f1aVar = (f1a) obj;
                f1aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = f1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                wo3 wo3Var = (wo3) obj;
                wo3Var.getClass();
                wo3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo3Var.g();
                return;
            case 20:
                l5a l5aVar = (l5a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5aVar.I = floatValue5;
                k5a k5aVar = l5aVar.a;
                k5aVar.setScaleX(1.0f - floatValue5);
                k5aVar.setScaleY(1.0f - l5aVar.I);
                l5aVar.invalidate();
                return;
            case 21:
                ((e8a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                qba qbaVar = (qba) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qbaVar.r = floatValue6;
                qbaVar.H.setScaleX(cn.V1(0.8f, 1.0f, floatValue6));
                qbaVar.H.setScaleY(cn.V1(0.8f, 1.0f, qbaVar.r));
                qbaVar.H.setAlpha(qbaVar.r);
                qbaVar.s.invalidate();
                qbaVar.w.invalidate();
                return;
            case 23:
                bca bcaVar = (bca) obj;
                bcaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bcaVar.j();
                return;
            case 24:
                ((bca) ((js8) obj).b).invalidate();
                return;
            case 25:
                ((gca) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                uda udaVar = (uda) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                udaVar.J = floatValue7;
                udaVar.setShown(floatValue7);
                udaVar.b(false);
                return;
            case 27:
                SecretMediaViewer secretMediaViewer = ((ffa) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((ffa) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            default:
                ((SecretMediaViewer) ((js8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
