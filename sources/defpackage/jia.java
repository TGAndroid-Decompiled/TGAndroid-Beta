package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class jia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public jia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        lya lyaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fv3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                coa coaVar = (coa) obj;
                coaVar.T0(coaVar.getTabProgress());
                return;
            case 2:
                ((wma) obj).h.invalidate();
                return;
            case 3:
                foa foaVar = (foa) obj;
                foaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                foaVar.invalidate();
                return;
            case 4:
                sqa sqaVar = (sqa) obj;
                sqaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sqaVar.invalidate();
                return;
            case 5:
                xra xraVar = (xra) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xraVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (zsb.I.o()) {
                    gl.h(colorMatrix, (1.0f - xraVar.w) * (-0.3f));
                }
                xraVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 6:
                tza tzaVar = (tza) obj;
                tzaVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.J1();
                return;
            case 7:
                ((sya) obj).h.invalidate();
                return;
            case 8:
                mya myaVar = (mya) obj;
                myaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                myaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (lyaVar = myaVar.I) != null && (z = lyaVar.l) && z) {
                    lyaVar.l = false;
                    lyaVar.b();
                }
                myaVar.invalidate();
                return;
            case 9:
                ((a0b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 10:
                h0b h0bVar = (h0b) obj;
                h0bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0bVar.invalidate();
                return;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th2 th2Var = ((x3b) obj).c;
                th2Var.setScaleX(floatValue3);
                th2Var.setScaleY(floatValue3);
                return;
            case 12:
                w4b w4bVar = (w4b) obj;
                w4bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4bVar.invalidate();
                return;
            case 13:
                c6b c6bVar = (c6b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c6bVar.e.setAlpha(1.0f - floatValue4);
                zf0 zf0Var = c6bVar.b;
                zf0Var.A0.f = floatValue4;
                c6bVar.c.invalidate();
                zf0Var.invalidate();
                return;
            case 14:
                ((q7b) obj).J1(valueAnimator);
                return;
            case 15:
                w7b w7bVar = (w7b) obj;
                w7bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w7bVar.a();
                return;
            case 16:
                i8b i8bVar = (i8b) obj;
                i8bVar.getClass();
                i8bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                z9b z9bVar = (z9b) obj;
                z9bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z9bVar.invalidate();
                return;
            case 18:
                jj9 jj9Var = (jj9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) jj9Var.d;
                dbb dbbVar = (dbb) arrayList.get(jj9Var.c);
                dbbVar.n = floatValue5;
                dbbVar.invalidate();
                int i = jj9Var.b;
                if (i != -1) {
                    dbb dbbVar2 = (dbb) arrayList.get(i);
                    dbbVar2.n = 1.0f - floatValue5;
                    dbbVar2.invalidate();
                    return;
                }
                return;
            case 19:
                dcb dcbVar = (dcb) obj;
                dcbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dcbVar.invalidate();
                dcbVar.requestLayout();
                dcbVar.L.requestLayout();
                return;
            case 20:
                idb idbVar = (idb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                idbVar.E = floatValue6;
                u1 u1Var = idbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, idbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, idbVar.E));
                idbVar.b.invalidate();
                return;
            case 21:
                vdb vdbVar = (vdb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vdbVar.r = floatValue7;
                phc phcVar = vdbVar.y;
                if (phcVar != null) {
                    phcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                vdbVar.a.invalidate();
                return;
            case 22:
                ((qeb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                ((seb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                gjb gjbVar = (gjb) obj;
                gjbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gjbVar.a.invalidate();
                return;
            case 25:
                nrb nrbVar = (nrb) obj;
                nrbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nrbVar.C.invalidate();
                return;
            case 26:
                pvb pvbVar = (pvb) obj;
                pvbVar.getClass();
                pvbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pvbVar.z0.invalidate();
                pvbVar.E0.invalidate();
                pvbVar.T1.setAlpha(pvbVar.q1);
                pvbVar.S1.invalidate();
                pvbVar.W0();
                return;
            case 27:
                pvb pvbVar2 = ((evb) obj).a;
                pvbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pvbVar2.z0.invalidate();
                pvbVar2.E0.invalidate();
                pvbVar2.T1.setAlpha(pvbVar2.q1);
                pvbVar2.S1.invalidate();
                pvbVar2.W0();
                return;
            case 28:
                rvb rvbVar = (rvb) ((cn3) ((fb) obj).b).b;
                rvbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rvbVar.invalidate();
                return;
            default:
                zvb zvbVar = (zvb) obj;
                zvbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zvbVar.invalidate();
                return;
        }
    }
}
