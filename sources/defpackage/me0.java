package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class me0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public me0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        float f;
        float f2;
        float f3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wb0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                rr0 rr0Var = (rr0) obj;
                rr0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rr0Var.f.invalidate();
                return;
            case 2:
                ov1 ov1Var = (ov1) obj;
                ov1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.m1.invalidate();
                return;
            case 3:
                mm2 mm2Var = (mm2) obj;
                mm2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mm2Var.p.invalidate();
                return;
            case 4:
                yk3 yk3Var = (yk3) obj;
                yk3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = yk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                ar3 ar3Var = (ar3) obj;
                ar3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ar3Var.I = true;
                ar3Var.invalidate();
                return;
            case 6:
                c1a c1aVar = ((lw5) obj).e.j1;
                int i = c1aVar.D1;
                if (i != -1 && (view = c1aVar.E1) != null) {
                    c1aVar.r1(i, view);
                    c1aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((jx5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                return;
            case 9:
                ig7 ig7Var = (ig7) obj;
                ig7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ig7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    ig7Var.c[i2].setTranslationX(gl.V1(ig7Var.e, 0, -gl.M(62.0f)));
                    ig7Var.c[i2].setVisibility(0);
                    TextView textView = ig7Var.c[i2];
                    float f4 = 0.0f;
                    if (i2 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    if (i2 == 1) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    textView.setAlpha(gl.S1(f, f2, ig7Var.e));
                    ig7Var.d[i2].setTranslationX(gl.V1(ig7Var.e, 0, -gl.M(62.0f)));
                    ig7Var.d[i2].setVisibility(0);
                    TextView textView2 = ig7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(gl.S1(f3, f4, ig7Var.e));
                }
                return;
            case 10:
                fp8 fp8Var = (fp8) obj;
                fp8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fp8Var.e();
                return;
            case 11:
                ((cp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                d8a d8aVar = (d8a) obj;
                d8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d8aVar.invalidate();
                return;
            case 13:
                joa joaVar = (joa) obj;
                joaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                joaVar.invalidate();
                return;
            case 14:
                eva evaVar = (eva) obj;
                evaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                evaVar.I = true;
                evaVar.invalidate();
                return;
            case 15:
                ((uvb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                boc bocVar = (boc) obj;
                View[] viewArr = bocVar.e;
                if (bocVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    bocVar.c = abs;
                    rnc rncVar = bocVar.N;
                    if (rncVar != null) {
                        rncVar.f(abs, bocVar.d, bocVar.b);
                    }
                }
                bocVar.x(false);
                return;
            default:
                cpc cpcVar = (cpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cpcVar.K = floatValue;
                bpc bpcVar = cpcVar.j0;
                if (bpcVar != null) {
                    ((epc) bpcVar).b.e0.d(cpcVar.Q, floatValue);
                }
                cpcVar.invalidate();
                return;
        }
    }
}
