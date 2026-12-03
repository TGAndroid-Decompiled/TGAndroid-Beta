package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class af0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public af0(Object obj, byte b) {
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
                ((kc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                es0 es0Var = (es0) obj;
                es0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es0Var.f.invalidate();
                return;
            case 2:
                cw1 cw1Var = (cw1) obj;
                cw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.m1.invalidate();
                return;
            case 3:
                bn2 bn2Var = (bn2) obj;
                bn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn2Var.p.invalidate();
                return;
            case 4:
                sl3 sl3Var = (sl3) obj;
                sl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = sl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                vr3 vr3Var = (vr3) obj;
                vr3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vr3Var.I = true;
                vr3Var.invalidate();
                return;
            case 6:
                s1a s1aVar = ((hx5) obj).e.j1;
                int i = s1aVar.D1;
                if (i != -1 && (view = s1aVar.E1) != null) {
                    s1aVar.s1(i, view);
                    s1aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((fy5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                return;
            case 9:
                dh7 dh7Var = (dh7) obj;
                dh7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    dh7Var.c[i2].setTranslationX(pl.W1(dh7Var.e, 0, -pl.M(62.0f)));
                    dh7Var.c[i2].setVisibility(0);
                    TextView textView = dh7Var.c[i2];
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
                    textView.setAlpha(pl.T1(f, f2, dh7Var.e));
                    dh7Var.d[i2].setTranslationX(pl.W1(dh7Var.e, 0, -pl.M(62.0f)));
                    dh7Var.d[i2].setVisibility(0);
                    TextView textView2 = dh7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(pl.T1(f3, f4, dh7Var.e));
                }
                return;
            case 10:
                up8 up8Var = (up8) obj;
                up8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.e();
                return;
            case 11:
                ((rp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                s8a s8aVar = (s8a) obj;
                s8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8aVar.invalidate();
                return;
            case 13:
                yoa yoaVar = (yoa) obj;
                yoaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yoaVar.invalidate();
                return;
            case 14:
                xva xvaVar = (xva) obj;
                xvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xvaVar.I = true;
                xvaVar.invalidate();
                return;
            case 15:
                ((mwb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                woc wocVar = (woc) obj;
                View[] viewArr = wocVar.e;
                if (wocVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    wocVar.c = abs;
                    moc mocVar = wocVar.N;
                    if (mocVar != null) {
                        mocVar.f(abs, wocVar.d, wocVar.b);
                    }
                }
                wocVar.w(false);
                return;
            default:
                xpc xpcVar = (xpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpcVar.K = floatValue;
                wpc wpcVar = xpcVar.j0;
                if (wpcVar != null) {
                    ((zpc) wpcVar).b.e0.d(xpcVar.Q, floatValue);
                }
                xpcVar.invalidate();
                return;
        }
    }
}
