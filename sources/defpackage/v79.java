package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class v79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public v79(Object obj, byte b) {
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
                w79 w79Var = (w79) obj;
                float V1 = cm.V1(valueAnimator.getAnimatedFraction(), w79Var.e);
                ProfileActivity profileActivity = w79Var.n;
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - V1;
                    g3bVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                w79Var.setScaleX(V1);
                w79Var.setScaleY(V1);
                w79Var.setAlpha(V1);
                return;
            case 1:
                z89 z89Var = (z89) obj;
                z89Var.L.E = cm.U1(z89Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 2:
                gb9 gb9Var = (gb9) obj;
                gb9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gb9Var.c();
                return;
            case 3:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                d69 d69Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                d69Var.V = floatValue;
                d69Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 4:
                od9 od9Var = (od9) obj;
                od9Var.H = cm.V1(valueAnimator.getAnimatedFraction(), od9Var.I);
                od9Var.h.setTextColor(lq2.f(od9Var.H, j6c.v0(null, j6c.t6, false), j6c.v0(null, j6c.k6, false)));
                return;
            case 5:
                jf9 jf9Var = (jf9) obj;
                jf9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf9Var.invalidate();
                return;
            case 6:
                ((tf9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                ej9 ej9Var = (ej9) obj;
                ej9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ej9Var.invalidate();
                return;
            case 8:
                pj9 pj9Var = (pj9) obj;
                pj9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj9Var.e.setAlpha(floatValue2);
                pj9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 9:
                hk9 hk9Var = (hk9) obj;
                hk9Var.F0 = ((Float) hk9Var.C0.getAnimatedValue()).floatValue();
                gfa gfaVar = hk9Var.W;
                if (gfaVar != null) {
                    gfaVar.invalidate();
                }
                hk9Var.invalidate();
                return;
            case 10:
                g93 g93Var = (g93) obj;
                g93Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g93Var.setScaleX(floatValue3);
                g93Var.setScaleY(floatValue3);
                ((hk9) g93Var.c).W.invalidate();
                return;
            case 11:
                ((lx2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 12:
                fk9 fk9Var = (fk9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fk9Var.M = floatValue4;
                ek9 ek9Var = fk9Var.b;
                if (fk9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ek9Var.setScaleY(floatValue4 * f);
                float f4 = fk9Var.M;
                if (fk9Var.x) {
                    f2 = 0.76f;
                }
                ek9Var.setScaleX(f4 * f2);
                return;
            case 13:
                xq9 xq9Var = (xq9) obj;
                xq9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq9Var.invalidateSelf();
                return;
            case 14:
                hz9 hz9Var = (hz9) obj;
                hz9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz9Var.requestLayout();
                hz9Var.invalidate();
                return;
            case 15:
                zz9 zz9Var = (zz9) obj;
                zz9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz9Var.t.run();
                return;
            case 16:
                p0a p0aVar = (p0a) obj;
                p0aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = p0aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 17:
                tn3 tn3Var = (tn3) obj;
                tn3Var.getClass();
                tn3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn3Var.g();
                return;
            case 18:
                x4a x4aVar = (x4a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x4aVar.I = floatValue5;
                w4a w4aVar = x4aVar.a;
                w4aVar.setScaleX(1.0f - floatValue5);
                w4aVar.setScaleY(1.0f - x4aVar.I);
                x4aVar.invalidate();
                return;
            case 19:
                ((q7a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                cba cbaVar = (cba) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbaVar.r = floatValue6;
                cbaVar.H.setScaleX(cm.U1(0.8f, 1.0f, floatValue6));
                cbaVar.H.setScaleY(cm.U1(0.8f, 1.0f, cbaVar.r));
                cbaVar.H.setAlpha(cbaVar.r);
                cbaVar.s.invalidate();
                cbaVar.w.invalidate();
                return;
            case 21:
                nba nbaVar = (nba) obj;
                nbaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nbaVar.j();
                return;
            case 22:
                ((nba) ((wr8) obj).b).invalidate();
                return;
            case 23:
                ((sba) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                fda fdaVar = (fda) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fdaVar.J = floatValue7;
                fdaVar.setShown(floatValue7);
                fdaVar.b(false);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = ((pea) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 26:
                SecretMediaViewer secretMediaViewer2 = ((pea) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            case 27:
                ((SecretMediaViewer) ((wr8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 28:
                zea zeaVar = (zea) obj;
                zeaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (zeaVar.W) {
                    zeaVar.R.invalidate();
                    return;
                }
                return;
            default:
                ((yga) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
