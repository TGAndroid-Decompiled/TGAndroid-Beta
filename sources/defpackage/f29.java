package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class f29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public f29(Object obj, byte b) {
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
                g29 g29Var = (g29) obj;
                g29Var.I.E = bm.U1(g29Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 1:
                m49 m49Var = (m49) obj;
                m49Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m49Var.c();
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                iz8 iz8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                iz8Var.S = floatValue;
                iz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                u69 u69Var = (u69) obj;
                u69Var.E = bm.V1(valueAnimator.getAnimatedFraction(), u69Var.F);
                u69Var.h.setTextColor(hp2.f(u69Var.E, eyb.v0(null, eyb.t6, false), eyb.v0(null, eyb.k6, false)));
                return;
            case 4:
                n89 n89Var = (n89) obj;
                n89Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n89Var.invalidate();
                return;
            case 5:
                ((w89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                gc9 gc9Var = (gc9) obj;
                gc9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gc9Var.invalidate();
                return;
            case 7:
                rc9 rc9Var = (rc9) obj;
                rc9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rc9Var.e.setAlpha(floatValue2);
                rc9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 8:
                kd9 kd9Var = (kd9) obj;
                kd9Var.C0 = ((Float) kd9Var.z0.getAnimatedValue()).floatValue();
                n7a n7aVar = kd9Var.T;
                if (n7aVar != null) {
                    n7aVar.invalidate();
                }
                kd9Var.invalidate();
                return;
            case 9:
                d83 d83Var = (d83) obj;
                d83Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d83Var.setScaleX(floatValue3);
                d83Var.setScaleY(floatValue3);
                ((kd9) d83Var.c).T.invalidate();
                return;
            case 10:
                ((fw2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 11:
                id9 id9Var = (id9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                id9Var.J = floatValue4;
                hd9 hd9Var = id9Var.b;
                if (id9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                hd9Var.setScaleY(floatValue4 * f);
                float f3 = id9Var.J;
                if (id9Var.x) {
                    f2 = 0.76f;
                }
                hd9Var.setScaleX(f3 * f2);
                return;
            case 12:
                yj9 yj9Var = (yj9) obj;
                yj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yj9Var.invalidateSelf();
                return;
            case 13:
                hs9 hs9Var = (hs9) obj;
                hs9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hs9Var.requestLayout();
                hs9Var.invalidate();
                return;
            case 14:
                at9 at9Var = (at9) obj;
                at9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                at9Var.t.run();
                return;
            case 15:
                qt9 qt9Var = (qt9) obj;
                qt9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = qt9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 16:
                gl3 gl3Var = (gl3) obj;
                gl3Var.getClass();
                gl3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl3Var.g();
                return;
            case 17:
                nx9 nx9Var = (nx9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nx9Var.F = floatValue5;
                mx9 mx9Var = nx9Var.a;
                mx9Var.setScaleX(1.0f - floatValue5);
                mx9Var.setScaleY(1.0f - nx9Var.F);
                nx9Var.invalidate();
                return;
            case 18:
                ((c0a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                k3a k3aVar = (k3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k3aVar.r = floatValue6;
                k3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                k3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, k3aVar.r));
                k3aVar.E.setAlpha(k3aVar.r);
                k3aVar.s.invalidate();
                k3aVar.w.invalidate();
                return;
            case 20:
                v3a v3aVar = (v3a) obj;
                v3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3aVar.j();
                return;
            case 21:
                ((v3a) ((dl8) obj).b).invalidate();
                return;
            case 22:
                ((a4a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                m5a m5aVar = (m5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m5aVar.G = floatValue7;
                m5aVar.setShown(floatValue7);
                m5aVar.b(false);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = ((x6a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 25:
                SecretMediaViewer secretMediaViewer2 = ((x6a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 26:
                ((SecretMediaViewer) ((dl8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 27:
                h7a h7aVar = (h7a) obj;
                h7aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
                    return;
                }
                return;
            case 28:
                ((c9a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                d9a d9aVar = (d9a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d9aVar.r = floatValue8;
                View view2 = d9aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue8);
                    return;
                }
                am3 am3Var = d9aVar.d;
                if (am3Var != null) {
                    am3Var.invalidate();
                    return;
                }
                return;
        }
    }
}
