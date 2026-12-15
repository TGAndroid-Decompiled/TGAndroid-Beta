package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class e29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public e29(Object obj, byte b) {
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
                f29 f29Var = (f29) obj;
                f29Var.I.E = bm.U1(f29Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 1:
                l49 l49Var = (l49) obj;
                l49Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l49Var.c();
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                hz8 hz8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                hz8Var.S = floatValue;
                hz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                t69 t69Var = (t69) obj;
                t69Var.E = bm.V1(valueAnimator.getAnimatedFraction(), t69Var.F);
                t69Var.h.setTextColor(hp2.f(t69Var.E, cyb.v0(null, cyb.t6, false), cyb.v0(null, cyb.k6, false)));
                return;
            case 4:
                m89 m89Var = (m89) obj;
                m89Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m89Var.invalidate();
                return;
            case 5:
                ((v89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                fc9 fc9Var = (fc9) obj;
                fc9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fc9Var.invalidate();
                return;
            case 7:
                qc9 qc9Var = (qc9) obj;
                qc9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc9Var.e.setAlpha(floatValue2);
                qc9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 8:
                jd9 jd9Var = (jd9) obj;
                jd9Var.C0 = ((Float) jd9Var.z0.getAnimatedValue()).floatValue();
                m7a m7aVar = jd9Var.T;
                if (m7aVar != null) {
                    m7aVar.invalidate();
                }
                jd9Var.invalidate();
                return;
            case 9:
                d83 d83Var = (d83) obj;
                d83Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d83Var.setScaleX(floatValue3);
                d83Var.setScaleY(floatValue3);
                ((jd9) d83Var.c).T.invalidate();
                return;
            case 10:
                ((fw2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 11:
                hd9 hd9Var = (hd9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hd9Var.J = floatValue4;
                gd9 gd9Var = hd9Var.b;
                if (hd9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                gd9Var.setScaleY(floatValue4 * f);
                float f3 = hd9Var.J;
                if (hd9Var.x) {
                    f2 = 0.76f;
                }
                gd9Var.setScaleX(f3 * f2);
                return;
            case 12:
                xj9 xj9Var = (xj9) obj;
                xj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xj9Var.invalidateSelf();
                return;
            case 13:
                gs9 gs9Var = (gs9) obj;
                gs9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs9Var.requestLayout();
                gs9Var.invalidate();
                return;
            case 14:
                zs9 zs9Var = (zs9) obj;
                zs9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zs9Var.t.run();
                return;
            case 15:
                pt9 pt9Var = (pt9) obj;
                pt9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = pt9Var.Y;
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
                mx9 mx9Var = (mx9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mx9Var.F = floatValue5;
                lx9 lx9Var = mx9Var.a;
                lx9Var.setScaleX(1.0f - floatValue5);
                lx9Var.setScaleY(1.0f - mx9Var.F);
                mx9Var.invalidate();
                return;
            case 18:
                ((b0a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                j3a j3aVar = (j3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j3aVar.r = floatValue6;
                j3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                j3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j3aVar.r));
                j3aVar.E.setAlpha(j3aVar.r);
                j3aVar.s.invalidate();
                j3aVar.w.invalidate();
                return;
            case 20:
                u3a u3aVar = (u3a) obj;
                u3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3aVar.j();
                return;
            case 21:
                ((u3a) ((cl8) obj).b).invalidate();
                return;
            case 22:
                ((z3a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                l5a l5aVar = (l5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5aVar.G = floatValue7;
                l5aVar.setShown(floatValue7);
                l5aVar.b(false);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = ((w6a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 25:
                SecretMediaViewer secretMediaViewer2 = ((w6a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 26:
                ((SecretMediaViewer) ((cl8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 27:
                g7a g7aVar = (g7a) obj;
                g7aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
                    return;
                }
                return;
            case 28:
                ((b9a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                c9a c9aVar = (c9a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c9aVar.r = floatValue8;
                View view2 = c9aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue8);
                    return;
                }
                am3 am3Var = c9aVar.d;
                if (am3Var != null) {
                    am3Var.invalidate();
                    return;
                }
                return;
        }
    }
}
