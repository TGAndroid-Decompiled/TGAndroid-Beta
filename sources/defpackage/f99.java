package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class f99 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public f99(Object obj, byte b) {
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
                g99 g99Var = (g99) obj;
                float[] fArr = g99Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                g99Var.J = animatedFraction;
                g99Var.e(true, cn.W1(animatedFraction, fArr));
                return;
            case 1:
                i99 i99Var = (i99) obj;
                float W1 = cn.W1(valueAnimator.getAnimatedFraction(), i99Var.e);
                ProfileActivity profileActivity = i99Var.n;
                c5b c5bVar = profileActivity.X0;
                if (c5bVar != null && !profileActivity.t2) {
                    float f3 = 1.0f - W1;
                    c5bVar.setScaleX(f3);
                    profileActivity.X0.setScaleY(f3);
                    profileActivity.X0.setAlpha(f3);
                }
                i99Var.setScaleX(W1);
                i99Var.setScaleY(W1);
                i99Var.setAlpha(W1);
                return;
            case 2:
                ka9 ka9Var = (ka9) obj;
                ka9Var.L.E = cn.V1(ka9Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 3:
                xc9 xc9Var = (xc9) obj;
                xc9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc9Var.c();
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                q79 q79Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                q79Var.V = floatValue;
                q79Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 5:
                gf9 gf9Var = (gf9) obj;
                gf9Var.H = cn.W1(valueAnimator.getAnimatedFraction(), gf9Var.I);
                gf9Var.h.setTextColor(or2.f(gf9Var.H, l8c.v0(null, l8c.t6, false), l8c.v0(null, l8c.k6, false)));
                return;
            case 6:
                eh9 eh9Var = (eh9) obj;
                eh9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eh9Var.invalidate();
                return;
            case 7:
                ((mh9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                zk9 zk9Var = (zk9) obj;
                zk9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk9Var.invalidate();
                return;
            case 9:
                jl9 jl9Var = (jl9) obj;
                jl9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jl9Var.e.setAlpha(floatValue2);
                jl9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 10:
                bm9 bm9Var = (bm9) obj;
                bm9Var.F0 = ((Float) bm9Var.C0.getAnimatedValue()).floatValue();
                wga wgaVar = bm9Var.W;
                if (wgaVar != null) {
                    wgaVar.invalidate();
                }
                bm9Var.invalidate();
                return;
            case 11:
                ka3 ka3Var = (ka3) obj;
                ka3Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ka3Var.setScaleX(floatValue3);
                ka3Var.setScaleY(floatValue3);
                ((bm9) ka3Var.c).W.invalidate();
                return;
            case 12:
                ((oy2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 13:
                zl9 zl9Var = (zl9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl9Var.M = floatValue4;
                yl9 yl9Var = zl9Var.b;
                if (zl9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                yl9Var.setScaleY(floatValue4 * f);
                float f4 = zl9Var.M;
                if (zl9Var.x) {
                    f2 = 0.76f;
                }
                yl9Var.setScaleX(f4 * f2);
                return;
            case 14:
                ps9 ps9Var = (ps9) obj;
                ps9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps9Var.invalidateSelf();
                return;
            case 15:
                y0a y0aVar = (y0a) obj;
                y0aVar.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y0aVar.requestLayout();
                y0aVar.invalidate();
                return;
            case 16:
                q1a q1aVar = (q1a) obj;
                q1aVar.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q1aVar.t.run();
                return;
            case 17:
                g2a g2aVar = (g2a) obj;
                g2aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = g2aVar.b0;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 18:
                yo3 yo3Var = (yo3) obj;
                yo3Var.getClass();
                yo3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yo3Var.g();
                return;
            case 19:
                m6a m6aVar = (m6a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m6aVar.I = floatValue5;
                l6a l6aVar = m6aVar.a;
                l6aVar.setScaleX(1.0f - floatValue5);
                l6aVar.setScaleY(1.0f - m6aVar.I);
                m6aVar.invalidate();
                return;
            case 20:
                ((e9a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                qca qcaVar = (qca) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qcaVar.r = floatValue6;
                qcaVar.H.setScaleX(cn.V1(0.8f, 1.0f, floatValue6));
                qcaVar.H.setScaleY(cn.V1(0.8f, 1.0f, qcaVar.r));
                qcaVar.H.setAlpha(qcaVar.r);
                qcaVar.s.invalidate();
                qcaVar.w.invalidate();
                return;
            case 22:
                bda bdaVar = (bda) obj;
                bdaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bdaVar.j();
                return;
            case 23:
                ((bda) ((jt8) obj).b).invalidate();
                return;
            case 24:
                ((gda) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                uea ueaVar = (uea) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ueaVar.J = floatValue7;
                ueaVar.setShown(floatValue7);
                ueaVar.b(false);
                return;
            case 26:
                SecretMediaViewer secretMediaViewer = ((fga) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                return;
            case 27:
                SecretMediaViewer secretMediaViewer2 = ((fga) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                return;
            case 28:
                ((SecretMediaViewer) ((jt8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            default:
                pga pgaVar = (pga) obj;
                pgaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (pgaVar.W) {
                    pgaVar.R.invalidate();
                    return;
                }
                return;
        }
    }
}
