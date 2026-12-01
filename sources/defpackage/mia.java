package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public mia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        oya oyaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gv3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                eoa eoaVar = (eoa) obj;
                eoaVar.T0(eoaVar.getTabProgress());
                return;
            case 2:
                ((zma) obj).h.invalidate();
                return;
            case 3:
                ioa ioaVar = (ioa) obj;
                ioaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioaVar.invalidate();
                return;
            case 4:
                vqa vqaVar = (vqa) obj;
                vqaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vqaVar.invalidate();
                return;
            case 5:
                asa asaVar = (asa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                asaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (ctb.I.o()) {
                    gl.h(colorMatrix, (1.0f - asaVar.w) * (-0.3f));
                }
                asaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 6:
                wza wzaVar = (wza) obj;
                wzaVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wzaVar.J1();
                return;
            case 7:
                ((vya) obj).h.invalidate();
                return;
            case 8:
                pya pyaVar = (pya) obj;
                pyaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pyaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (oyaVar = pyaVar.I) != null && (z = oyaVar.l) && z) {
                    oyaVar.l = false;
                    oyaVar.b();
                }
                pyaVar.invalidate();
                return;
            case 9:
                ((d0b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 10:
                k0b k0bVar = (k0b) obj;
                k0bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k0bVar.invalidate();
                return;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th2 th2Var = ((a4b) obj).c;
                th2Var.setScaleX(floatValue3);
                th2Var.setScaleY(floatValue3);
                return;
            case 12:
                z4b z4bVar = (z4b) obj;
                z4bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4bVar.invalidate();
                return;
            case 13:
                f6b f6bVar = (f6b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f6bVar.e.setAlpha(1.0f - floatValue4);
                zf0 zf0Var = f6bVar.b;
                zf0Var.A0.f = floatValue4;
                f6bVar.c.invalidate();
                zf0Var.invalidate();
                return;
            case 14:
                ((t7b) obj).J1(valueAnimator);
                return;
            case 15:
                z7b z7bVar = (z7b) obj;
                z7bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z7bVar.a();
                return;
            case 16:
                l8b l8bVar = (l8b) obj;
                l8bVar.getClass();
                l8bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                cab cabVar = (cab) obj;
                cabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cabVar.invalidate();
                return;
            case 18:
                mj9 mj9Var = (mj9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) mj9Var.d;
                gbb gbbVar = (gbb) arrayList.get(mj9Var.c);
                gbbVar.n = floatValue5;
                gbbVar.invalidate();
                int i = mj9Var.b;
                if (i != -1) {
                    gbb gbbVar2 = (gbb) arrayList.get(i);
                    gbbVar2.n = 1.0f - floatValue5;
                    gbbVar2.invalidate();
                    return;
                }
                return;
            case 19:
                gcb gcbVar = (gcb) obj;
                gcbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gcbVar.invalidate();
                gcbVar.requestLayout();
                gcbVar.L.requestLayout();
                return;
            case 20:
                ldb ldbVar = (ldb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ldbVar.E = floatValue6;
                u1 u1Var = ldbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, ldbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, ldbVar.E));
                ldbVar.b.invalidate();
                return;
            case 21:
                ydb ydbVar = (ydb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ydbVar.r = floatValue7;
                shc shcVar = ydbVar.y;
                if (shcVar != null) {
                    shcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                ydbVar.a.invalidate();
                return;
            case 22:
                ((teb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                ((veb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                jjb jjbVar = (jjb) obj;
                jjbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jjbVar.a.invalidate();
                return;
            case 25:
                qrb qrbVar = (qrb) obj;
                qrbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qrbVar.C.invalidate();
                return;
            case 26:
                svb svbVar = (svb) obj;
                svbVar.getClass();
                svbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                svbVar.z0.invalidate();
                svbVar.E0.invalidate();
                svbVar.T1.setAlpha(svbVar.q1);
                svbVar.S1.invalidate();
                svbVar.W0();
                return;
            case 27:
                svb svbVar2 = ((hvb) obj).a;
                svbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                svbVar2.z0.invalidate();
                svbVar2.E0.invalidate();
                svbVar2.T1.setAlpha(svbVar2.q1);
                svbVar2.S1.invalidate();
                svbVar2.W0();
                return;
            case 28:
                uvb uvbVar = (uvb) ((dn3) ((fb) obj).b).b;
                uvbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uvbVar.invalidate();
                return;
            default:
                cwb cwbVar = (cwb) obj;
                cwbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cwbVar.invalidate();
                return;
        }
    }
}
