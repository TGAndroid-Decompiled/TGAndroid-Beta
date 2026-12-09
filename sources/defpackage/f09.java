package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class f09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public f09(Object obj, byte b) {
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
                g09 g09Var = (g09) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), g09Var.e);
                ProfileActivity profileActivity = g09Var.n;
                eua euaVar = profileActivity.U0;
                if (euaVar != null && !profileActivity.q2) {
                    float f3 = 1.0f - V1;
                    euaVar.setScaleX(f3);
                    profileActivity.U0.setScaleY(f3);
                    profileActivity.U0.setAlpha(f3);
                }
                g09Var.setScaleX(V1);
                g09Var.setScaleY(V1);
                g09Var.setAlpha(V1);
                return;
            case 1:
                j19 j19Var = (j19) obj;
                j19Var.I.E = bm.U1(j19Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 2:
                r39 r39Var = (r39) obj;
                r39Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r39Var.c();
                return;
            case 3:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                my8 my8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                my8Var.S = floatValue;
                my8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 4:
                z59 z59Var = (z59) obj;
                z59Var.E = bm.V1(valueAnimator.getAnimatedFraction(), z59Var.F);
                z59Var.h.setTextColor(vo2.f(z59Var.E, nwb.x0(null, nwb.z6, false), nwb.x0(null, nwb.q6, false)));
                return;
            case 5:
                s79 s79Var = (s79) obj;
                s79Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s79Var.invalidate();
                return;
            case 6:
                ((a89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                kb9 kb9Var = (kb9) obj;
                kb9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kb9Var.invalidate();
                return;
            case 8:
                vb9 vb9Var = (vb9) obj;
                vb9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vb9Var.e.setAlpha(floatValue2);
                vb9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 9:
                nc9 nc9Var = (nc9) obj;
                nc9Var.C0 = ((Float) nc9Var.z0.getAnimatedValue()).floatValue();
                pu puVar = nc9Var.T;
                if (puVar != null) {
                    puVar.invalidate();
                }
                nc9Var.invalidate();
                return;
            case 10:
                r73 r73Var = (r73) obj;
                r73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r73Var.setScaleX(floatValue3);
                r73Var.setScaleY(floatValue3);
                ((nc9) r73Var.c).T.invalidate();
                return;
            case 11:
                ((vv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 12:
                lc9 lc9Var = (lc9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lc9Var.J = floatValue4;
                kc9 kc9Var = lc9Var.b;
                if (lc9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                kc9Var.setScaleY(floatValue4 * f);
                float f4 = lc9Var.J;
                if (lc9Var.x) {
                    f2 = 0.76f;
                }
                kc9Var.setScaleX(f4 * f2);
                return;
            case 13:
                bj9 bj9Var = (bj9) obj;
                bj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj9Var.invalidateSelf();
                return;
            case 14:
                gr9 gr9Var = (gr9) obj;
                gr9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr9Var.requestLayout();
                gr9Var.invalidate();
                return;
            case 15:
                yr9 yr9Var = (yr9) obj;
                yr9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yr9Var.t.run();
                return;
            case 16:
                os9 os9Var = (os9) obj;
                os9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = os9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 17:
                tk3 tk3Var = (tk3) obj;
                tk3Var.getClass();
                tk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tk3Var.g();
                return;
            case 18:
                mw9 mw9Var = (mw9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mw9Var.F = floatValue5;
                lw9 lw9Var = mw9Var.a;
                lw9Var.setScaleX(1.0f - floatValue5);
                lw9Var.setScaleY(1.0f - mw9Var.F);
                mw9Var.invalidate();
                return;
            case 19:
                ((cz9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                j2a j2aVar = (j2a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j2aVar.r = floatValue6;
                j2aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                j2aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j2aVar.r));
                j2aVar.E.setAlpha(j2aVar.r);
                j2aVar.s.invalidate();
                j2aVar.w.invalidate();
                return;
            case 21:
                u2a u2aVar = (u2a) obj;
                u2aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u2aVar.j();
                return;
            case 22:
                ((u2a) ((ik8) obj).b).invalidate();
                return;
            case 23:
                ((z2a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                m4a m4aVar = (m4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m4aVar.G = floatValue7;
                m4aVar.setShown(floatValue7);
                m4aVar.b(false);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = ((x5a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 26:
                SecretMediaViewer secretMediaViewer2 = ((x5a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 27:
                ((SecretMediaViewer) ((ik8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 28:
                h6a h6aVar = (h6a) obj;
                h6aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
                    return;
                }
                return;
            default:
                ((b8a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
