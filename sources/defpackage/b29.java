package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class b29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public b29(Object obj, byte b) {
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
                c29 c29Var = (c29) obj;
                c29Var.I.E = bm.U1(c29Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 1:
                i49 i49Var = (i49) obj;
                i49Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i49Var.c();
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                dz8 dz8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                dz8Var.S = floatValue;
                dz8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                q69 q69Var = (q69) obj;
                q69Var.E = bm.V1(valueAnimator.getAnimatedFraction(), q69Var.F);
                q69Var.h.setTextColor(hp2.f(q69Var.E, vxb.v0(null, vxb.t6, false), vxb.v0(null, vxb.k6, false)));
                return;
            case 4:
                j89 j89Var = (j89) obj;
                j89Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j89Var.invalidate();
                return;
            case 5:
                ((s89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                cc9 cc9Var = (cc9) obj;
                cc9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cc9Var.invalidate();
                return;
            case 7:
                nc9 nc9Var = (nc9) obj;
                nc9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nc9Var.e.setAlpha(floatValue2);
                nc9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 8:
                gd9 gd9Var = (gd9) obj;
                gd9Var.C0 = ((Float) gd9Var.z0.getAnimatedValue()).floatValue();
                j7a j7aVar = gd9Var.T;
                if (j7aVar != null) {
                    j7aVar.invalidate();
                }
                gd9Var.invalidate();
                return;
            case 9:
                d83 d83Var = (d83) obj;
                d83Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d83Var.setScaleX(floatValue3);
                d83Var.setScaleY(floatValue3);
                ((gd9) d83Var.c).T.invalidate();
                return;
            case 10:
                ((fw2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 11:
                ed9 ed9Var = (ed9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed9Var.J = floatValue4;
                dd9 dd9Var = ed9Var.b;
                if (ed9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                dd9Var.setScaleY(floatValue4 * f);
                float f3 = ed9Var.J;
                if (ed9Var.x) {
                    f2 = 0.76f;
                }
                dd9Var.setScaleX(f3 * f2);
                return;
            case 12:
                uj9 uj9Var = (uj9) obj;
                uj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uj9Var.invalidateSelf();
                return;
            case 13:
                ds9 ds9Var = (ds9) obj;
                ds9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds9Var.requestLayout();
                ds9Var.invalidate();
                return;
            case 14:
                ws9 ws9Var = (ws9) obj;
                ws9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ws9Var.t.run();
                return;
            case 15:
                mt9 mt9Var = (mt9) obj;
                mt9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = mt9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 16:
                fl3 fl3Var = (fl3) obj;
                fl3Var.getClass();
                fl3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fl3Var.g();
                return;
            case 17:
                jx9 jx9Var = (jx9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jx9Var.F = floatValue5;
                ix9 ix9Var = jx9Var.a;
                ix9Var.setScaleX(1.0f - floatValue5);
                ix9Var.setScaleY(1.0f - jx9Var.F);
                jx9Var.invalidate();
                return;
            case 18:
                ((yz9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                g3a g3aVar = (g3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g3aVar.r = floatValue6;
                g3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                g3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, g3aVar.r));
                g3aVar.E.setAlpha(g3aVar.r);
                g3aVar.s.invalidate();
                g3aVar.w.invalidate();
                return;
            case 20:
                r3a r3aVar = (r3a) obj;
                r3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r3aVar.j();
                return;
            case 21:
                ((r3a) ((zk8) obj).b).invalidate();
                return;
            case 22:
                ((w3a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                i5a i5aVar = (i5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5aVar.G = floatValue7;
                i5aVar.setShown(floatValue7);
                i5aVar.b(false);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = ((t6a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 25:
                SecretMediaViewer secretMediaViewer2 = ((t6a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 26:
                ((SecretMediaViewer) ((zk8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 27:
                d7a d7aVar = (d7a) obj;
                d7aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (d7aVar.T) {
                    d7aVar.O.invalidate();
                    return;
                }
                return;
            case 28:
                ((y8a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                z8a z8aVar = (z8a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z8aVar.r = floatValue8;
                View view2 = z8aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue8);
                    return;
                }
                zl3 zl3Var = z8aVar.d;
                if (zl3Var != null) {
                    zl3Var.invalidate();
                    return;
                }
                return;
        }
    }
}
