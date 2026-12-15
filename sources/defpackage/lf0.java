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
                ps0 ps0Var = (ps0) obj;
                ps0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps0Var.f.invalidate();
                return;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.Na = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.m1.invalidate();
                return;
            case 3:
                vn2 vn2Var = (vn2) obj;
                vn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn2Var.p.invalidate();
                return;
            case 4:
                om3 om3Var = (om3) obj;
                om3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = om3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                ts3 ts3Var = (ts3) obj;
                ts3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ts3Var.I = true;
                ts3Var.invalidate();
                return;
            case 6:
                zc9 zc9Var = ((yz5) obj).e.j1;
                int i = zc9Var.D1;
                if (i != -1 && (view = zc9Var.E1) != null) {
                    zc9Var.s1(i, view);
                    zc9Var.invalidate();
                    return;
                }
                return;
            case 7:
                ((x06) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 9:
                rj7 rj7Var = (rj7) obj;
                rj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rj7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    rj7Var.c[i2].setTranslationX(bm.X1(rj7Var.e, 0, -bm.M(62.0f)));
                    rj7Var.c[i2].setVisibility(0);
                    TextView textView = rj7Var.c[i2];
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
                    textView.setAlpha(bm.U1(f, f2, rj7Var.e));
                    rj7Var.d[i2].setTranslationX(bm.X1(rj7Var.e, 0, -bm.M(62.0f)));
                    rj7Var.d[i2].setVisibility(0);
                    TextView textView2 = rj7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(bm.U1(f3, f4, rj7Var.e));
                }
                return;
            case 10:
                lt8 lt8Var = (lt8) obj;
                lt8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.e();
                return;
            case 11:
                ((it8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ica icaVar = (ica) obj;
                icaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icaVar.invalidate();
                return;
            case 13:
                wsa wsaVar = (wsa) obj;
                wsaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wsaVar.invalidate();
                return;
            case 14:
                zza zzaVar = (zza) obj;
                zzaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zzaVar.I = true;
                zzaVar.invalidate();
                return;
            case 15:
                ((a1c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                htc htcVar = (htc) obj;
                View[] viewArr = htcVar.e;
                if (htcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    htcVar.c = abs;
                    xsc xscVar = htcVar.N;
                    if (xscVar != null) {
                        xscVar.g(abs, htcVar.d, htcVar.b);
                    }
                }
                htcVar.x(false);
                return;
            default:
                iuc iucVar = (iuc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iucVar.K = floatValue;
                huc hucVar = iucVar.j0;
                if (hucVar != null) {
                    ((kuc) hucVar).b.e0.d(iucVar.Q, floatValue);
                }
                iucVar.invalidate();
                return;
        }
    }
}
