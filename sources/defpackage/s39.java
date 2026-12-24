package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class s39 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public s39(Object obj, byte b) {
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
                t39 t39Var = (t39) obj;
                t39Var.I.E = bm.V1(t39Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 1:
                h69 h69Var = (h69) obj;
                h69Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h69Var.c();
                return;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                z09 z09Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                z09Var.S = floatValue;
                z09Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 3:
                q89 q89Var = (q89) obj;
                q89Var.E = bm.W1(valueAnimator.getAnimatedFraction(), q89Var.F);
                q89Var.h.setTextColor(fp2.f(q89Var.E, p0c.v0(null, p0c.t6, false), p0c.v0(null, p0c.k6, false)));
                return;
            case 4:
                ka9 ka9Var = (ka9) obj;
                ka9Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ka9Var.invalidate();
                return;
            case 5:
                ((sa9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ee9 ee9Var = (ee9) obj;
                ee9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ee9Var.invalidate();
                return;
            case 7:
                pe9 pe9Var = (pe9) obj;
                pe9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pe9Var.e.setAlpha(floatValue2);
                pe9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 8:
                hf9 hf9Var = (hf9) obj;
                hf9Var.C0 = ((Float) hf9Var.z0.getAnimatedValue()).floatValue();
                k9a k9aVar = hf9Var.T;
                if (k9aVar != null) {
                    k9aVar.invalidate();
                }
                hf9Var.invalidate();
                return;
            case 9:
                y73 y73Var = (y73) obj;
                y73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y73Var.setScaleX(floatValue3);
                y73Var.setScaleY(floatValue3);
                ((hf9) y73Var.c).T.invalidate();
                return;
            case 10:
                ((dw2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 11:
                ff9 ff9Var = (ff9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff9Var.J = floatValue4;
                ef9 ef9Var = ff9Var.b;
                if (ff9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ef9Var.setScaleY(floatValue4 * f);
                float f3 = ff9Var.J;
                if (ff9Var.x) {
                    f2 = 0.76f;
                }
                ef9Var.setScaleX(f3 * f2);
                return;
            case 12:
                vl9 vl9Var = (vl9) obj;
                vl9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl9Var.invalidateSelf();
                return;
            case 13:
                eu9 eu9Var = (eu9) obj;
                eu9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu9Var.requestLayout();
                eu9Var.invalidate();
                return;
            case 14:
                xu9 xu9Var = (xu9) obj;
                xu9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xu9Var.t.run();
                return;
            case 15:
                nv9 nv9Var = (nv9) obj;
                nv9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = nv9Var.Y;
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
                kz9 kz9Var = (kz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz9Var.F = floatValue5;
                jz9 jz9Var = kz9Var.a;
                jz9Var.setScaleX(1.0f - floatValue5);
                jz9Var.setScaleY(1.0f - kz9Var.F);
                kz9Var.invalidate();
                return;
            case 18:
                ((x1a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                g5a g5aVar = (g5a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g5aVar.r = floatValue6;
                g5aVar.E.setScaleX(bm.V1(0.8f, 1.0f, floatValue6));
                g5aVar.E.setScaleY(bm.V1(0.8f, 1.0f, g5aVar.r));
                g5aVar.E.setAlpha(g5aVar.r);
                g5aVar.s.invalidate();
                g5aVar.w.invalidate();
                return;
            case 20:
                r5a r5aVar = (r5a) obj;
                r5aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.j();
                return;
            case 21:
                ((r5a) ((wm8) obj).b).invalidate();
                return;
            case 22:
                ((w5a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                k7a k7aVar = (k7a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k7aVar.G = floatValue7;
                k7aVar.setShown(floatValue7);
                k7aVar.b(false);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = ((u8a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 25:
                SecretMediaViewer secretMediaViewer2 = ((u8a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 26:
                ((SecretMediaViewer) ((wm8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 27:
                e9a e9aVar = (e9a) obj;
                e9aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (e9aVar.T) {
                    e9aVar.O.invalidate();
                    return;
                }
                return;
            case 28:
                ((zaa) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                aba abaVar = (aba) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abaVar.r = floatValue8;
                View view2 = abaVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue8);
                    return;
                }
                zl3 zl3Var = abaVar.d;
                if (zl3Var != null) {
                    zl3Var.invalidate();
                    return;
                }
                return;
        }
    }
}
