package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class lf0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public lf0(Object obj, byte b) {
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
                ((vc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                zv1 zv1Var = (zv1) obj;
                zv1Var.Pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.n1.invalidate();
                return;
            case 2:
                tn2 tn2Var = (tn2) obj;
                tn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn2Var.p.invalidate();
                return;
            case 3:
                om3 om3Var = (om3) obj;
                om3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = om3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 4:
                ws3 ws3Var = (ws3) obj;
                ws3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ws3Var.I = true;
                ws3Var.invalidate();
                return;
            case 5:
                r6a r6aVar = ((j06) obj).e.j1;
                int i = r6aVar.D1;
                if (i != -1 && (view = r6aVar.E1) != null) {
                    r6aVar.t1(i, view);
                    r6aVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((i16) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 8:
                sk7 sk7Var = (sk7) obj;
                sk7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sk7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    sk7Var.c[i2].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    sk7Var.c[i2].setVisibility(0);
                    TextView textView = sk7Var.c[i2];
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
                    textView.setAlpha(bm.V1(f, f2, sk7Var.e));
                    sk7Var.d[i2].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    sk7Var.d[i2].setVisibility(0);
                    TextView textView2 = sk7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(bm.V1(f3, f4, sk7Var.e));
                }
                return;
            case 9:
                cv8 cv8Var = (cv8) obj;
                cv8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.e();
                return;
            case 10:
                ((yu8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                dea deaVar = (dea) obj;
                deaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                deaVar.invalidate();
                return;
            case 12:
                nua nuaVar = (nua) obj;
                nuaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nuaVar.invalidate();
                return;
            case 13:
                v1b v1bVar = (v1b) obj;
                v1bVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1bVar.I = true;
                v1bVar.invalidate();
                return;
            case 14:
                ((k3c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                owc owcVar = (owc) obj;
                View[] viewArr = owcVar.e;
                if (owcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    owcVar.c = abs;
                    ewc ewcVar = owcVar.N;
                    if (ewcVar != null) {
                        ewcVar.g(abs, owcVar.d, owcVar.b);
                    }
                }
                owcVar.x(false);
                return;
            default:
                oxc oxcVar = (oxc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxcVar.K = floatValue;
                nxc nxcVar = oxcVar.j0;
                if (nxcVar != null) {
                    ((qxc) nxcVar).b.e0.d(oxcVar.Q, floatValue);
                }
                oxcVar.invalidate();
                return;
        }
    }
}
