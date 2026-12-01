package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public nia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        pya pyaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fv3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                foa foaVar = (foa) obj;
                foaVar.T0(foaVar.getTabProgress());
                return;
            case 2:
                ((zma) obj).h.invalidate();
                return;
            case 3:
                joa joaVar = (joa) obj;
                joaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                joaVar.invalidate();
                return;
            case 4:
                wqa wqaVar = (wqa) obj;
                wqaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wqaVar.invalidate();
                return;
            case 5:
                bsa bsaVar = (bsa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bsaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (etb.I.o()) {
                    gl.h(colorMatrix, (1.0f - bsaVar.w) * (-0.3f));
                }
                bsaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 6:
                xza xzaVar = (xza) obj;
                xzaVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xzaVar.J1();
                return;
            case 7:
                ((wya) obj).h.invalidate();
                return;
            case 8:
                qya qyaVar = (qya) obj;
                qyaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qyaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (pyaVar = qyaVar.I) != null && (z = pyaVar.l) && z) {
                    pyaVar.l = false;
                    pyaVar.b();
                }
                qyaVar.invalidate();
                return;
            case 9:
                ((e0b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 10:
                l0b l0bVar = (l0b) obj;
                l0bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0bVar.invalidate();
                return;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th2 th2Var = ((b4b) obj).c;
                th2Var.setScaleX(floatValue3);
                th2Var.setScaleY(floatValue3);
                return;
            case 12:
                a5b a5bVar = (a5b) obj;
                a5bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a5bVar.invalidate();
                return;
            case 13:
                g6b g6bVar = (g6b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6bVar.e.setAlpha(1.0f - floatValue4);
                zf0 zf0Var = g6bVar.b;
                zf0Var.A0.f = floatValue4;
                g6bVar.c.invalidate();
                zf0Var.invalidate();
                return;
            case 14:
                ((u7b) obj).J1(valueAnimator);
                return;
            case 15:
                a8b a8bVar = (a8b) obj;
                a8bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8bVar.a();
                return;
            case 16:
                m8b m8bVar = (m8b) obj;
                m8bVar.getClass();
                m8bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                dab dabVar = (dab) obj;
                dabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dabVar.invalidate();
                return;
            case 18:
                mj9 mj9Var = (mj9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) mj9Var.d;
                hbb hbbVar = (hbb) arrayList.get(mj9Var.c);
                hbbVar.n = floatValue5;
                hbbVar.invalidate();
                int i = mj9Var.b;
                if (i != -1) {
                    hbb hbbVar2 = (hbb) arrayList.get(i);
                    hbbVar2.n = 1.0f - floatValue5;
                    hbbVar2.invalidate();
                    return;
                }
                return;
            case 19:
                hcb hcbVar = (hcb) obj;
                hcbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hcbVar.invalidate();
                hcbVar.requestLayout();
                hcbVar.L.requestLayout();
                return;
            case 20:
                mdb mdbVar = (mdb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mdbVar.E = floatValue6;
                u1 u1Var = mdbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, mdbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, mdbVar.E));
                mdbVar.b.invalidate();
                return;
            case 21:
                zdb zdbVar = (zdb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zdbVar.r = floatValue7;
                vhc vhcVar = zdbVar.y;
                if (vhcVar != null) {
                    vhcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                zdbVar.a.invalidate();
                return;
            case 22:
                ((ueb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                ((web) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                kjb kjbVar = (kjb) obj;
                kjbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kjbVar.a.invalidate();
                return;
            case 25:
                srb srbVar = (srb) obj;
                srbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.C.invalidate();
                return;
            case 26:
                uvb uvbVar = (uvb) obj;
                uvbVar.getClass();
                uvbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uvbVar.z0.invalidate();
                uvbVar.E0.invalidate();
                uvbVar.T1.setAlpha(uvbVar.q1);
                uvbVar.S1.invalidate();
                uvbVar.X0();
                return;
            case 27:
                uvb uvbVar2 = ((jvb) obj).a;
                uvbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uvbVar2.z0.invalidate();
                uvbVar2.E0.invalidate();
                uvbVar2.T1.setAlpha(uvbVar2.q1);
                uvbVar2.S1.invalidate();
                uvbVar2.X0();
                return;
            case 28:
                wvb wvbVar = (wvb) ((cn3) ((fb) obj).b).b;
                wvbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wvbVar.invalidate();
                return;
            default:
                ewb ewbVar = (ewb) obj;
                ewbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.invalidate();
                return;
        }
    }
}
