package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class dz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public dz1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ez1) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12 s12Var = ((x02) obj).e;
                p02 p02Var = s12Var.u3;
                p02Var.setAlpha(1.0f - floatValue);
                s12Var.B3.setAlpha(floatValue);
                float M = floatValue * hl.M(36.0f);
                s12Var.C3 = M;
                p02Var.setTranslationY(M);
                return;
            case 2:
                p02 p02Var2 = (p02) obj;
                s12 s12Var2 = p02Var2.b;
                s12Var2.S3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12Var2.z2.invalidate();
                s12Var2.A2.invalidate();
                p02Var2.invalidate();
                return;
            case 3:
                ((m42) obj).W(valueAnimator);
                return;
            case 4:
                g62 g62Var = (g62) obj;
                g62Var.getClass();
                g62Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g62Var.O.z.invalidate();
                return;
            case 5:
                jb2 jb2Var = (jb2) obj;
                cv1 cv1Var = jb2Var.F;
                if (cv1Var != null) {
                    cv1Var.O7();
                    if (cv1Var.b9 != null) {
                        cv1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                jb2Var.G.invalidate();
                return;
            case 6:
                fc2 fc2Var = (fc2) obj;
                fc2Var.Z9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fc2Var.invalidate();
                return;
            case 7:
                zd2 zd2Var = (zd2) obj;
                zd2Var.getClass();
                zd2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = zd2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 8:
                ce2 ce2Var = (ce2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ce2Var.d = floatValue2;
                ce2Var.setShown(floatValue2);
                ce2Var.a(false);
                return;
            case 9:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ee2 ee2Var = ((ge2) obj).b;
                if (ee2Var != null) {
                    ee2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 10:
                ye2 ye2Var = (ye2) obj;
                ye2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ye2Var.C1.setTranslationY((-hl.M(7.0f)) * ye2Var.Z1);
                return;
            case 11:
                yk2 yk2Var = (yk2) obj;
                yk2Var.getClass();
                yk2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk2Var.invalidate();
                if (yk2Var.getParent() != null) {
                    ((ViewGroup) yk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 12:
                ik2 ik2Var = (ik2) obj;
                ik2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ik2Var.invalidate();
                if (ik2Var.getParent() != null) {
                    ((ViewGroup) ik2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 13:
                ol2 ol2Var = (ol2) obj;
                ol2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ol2Var.a.invalidate();
                return;
            case 14:
                nn2 nn2Var = (nn2) obj;
                nn2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                nn2Var.invalidate();
                return;
            case 15:
                oy2 oy2Var = (oy2) obj;
                oy2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = oy2Var.G;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 16:
                ah3 ah3Var = (ah3) obj;
                ah3Var.P.e = hl.S1(0.0f, 1.0f - ah3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ah3Var.invalidate();
                return;
            case 17:
                ((ck3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 18:
                ((lm3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 19:
                xy3 xy3Var = (xy3) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xy3Var.D1 = floatValue4;
                xy3Var.q1.setAlpha(floatValue4);
                xy3Var.u1.setAlpha(xy3Var.D1);
                xy3Var.v1.setAlpha(xy3Var.D1);
                xy3Var.b.invalidate();
                return;
            case 20:
                qy3 qy3Var = (qy3) obj;
                qy3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (qy3Var.getParent() instanceof View) {
                    ((View) qy3Var.getParent()).invalidate();
                    return;
                }
                return;
            case 21:
                ty3 ty3Var = (ty3) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty3Var.w = floatValue5;
                TextView textView = ty3Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - ty3Var.w);
                textView.setAlpha(1.0f - ty3Var.w);
                TextView textView2 = ty3Var.d;
                textView2.setScaleX(ty3Var.w);
                textView2.setScaleY(ty3Var.w);
                textView2.setAlpha(ty3Var.w);
                return;
            case 22:
                gz3 gz3Var = (gz3) obj;
                gz3Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz3Var.d();
                return;
            case 23:
                iz3 iz3Var = (iz3) obj;
                iz3Var.getClass();
                iz3Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz3Var.invalidate();
                iz3Var.requestLayout();
                iz3Var.c();
                iz3Var.s.b.invalidate();
                return;
            case 24:
                j24 j24Var = (j24) obj;
                j24Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j24Var.invalidate();
                return;
            case 25:
                o24 o24Var = (o24) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o24Var.x = floatValue6;
                View view2 = o24Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                st stVar = o24Var.s;
                if (stVar != null) {
                    stVar.invalidate();
                    return;
                }
                return;
            case 26:
                fa4 fa4Var = (fa4) obj;
                fa4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa4Var.b();
                fa4Var.invalidate();
                return;
            case 27:
                kg4 kg4Var = (kg4) obj;
                kg4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kg4Var.invalidate();
                return;
            case 28:
                ((ih4) obj).f(valueAnimator);
                return;
            default:
                ih4 ih4Var = ((ah4) obj).F;
                ih4Var.G.invalidate();
                ih4Var.invalidate();
                return;
        }
    }
}
