package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dja implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public dja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        iza izaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                uoa uoaVar = (uoa) obj;
                uoaVar.X0(uoaVar.getTabProgress());
                return;
            case 2:
                ((pna) obj).h.invalidate();
                return;
            case 3:
                yoa yoaVar = (yoa) obj;
                yoaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yoaVar.invalidate();
                return;
            case 4:
                mra mraVar = (mra) obj;
                mraVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mraVar.invalidate();
                return;
            case 5:
                usa usaVar = (usa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                usaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (wtb.I.o()) {
                    pl.h(colorMatrix, (1.0f - usaVar.w) * (-0.3f));
                }
                usaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 6:
                q0b q0bVar = (q0b) obj;
                q0bVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q0bVar.J1();
                return;
            case 7:
                ((pza) obj).h.invalidate();
                return;
            case 8:
                jza jzaVar = (jza) obj;
                jzaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jzaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (izaVar = jzaVar.I) != null && (z = izaVar.l) && z) {
                    izaVar.l = false;
                    izaVar.b();
                }
                jzaVar.invalidate();
                return;
            case 9:
                ((x0b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 10:
                e1b e1bVar = (e1b) obj;
                e1bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e1bVar.invalidate();
                return;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi2 hi2Var = ((u4b) obj).c;
                hi2Var.setScaleX(floatValue3);
                hi2Var.setScaleY(floatValue3);
                return;
            case 12:
                t5b t5bVar = (t5b) obj;
                t5bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5bVar.invalidate();
                return;
            case 13:
                z6b z6bVar = (z6b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6bVar.e.setAlpha(1.0f - floatValue4);
                ng0 ng0Var = z6bVar.b;
                ng0Var.A0.f = floatValue4;
                z6bVar.c.invalidate();
                ng0Var.invalidate();
                return;
            case 14:
                ((n8b) obj).K1(valueAnimator);
                return;
            case 15:
                t8b t8bVar = (t8b) obj;
                t8bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t8bVar.a();
                return;
            case 16:
                f9b f9bVar = (f9b) obj;
                f9bVar.getClass();
                f9bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                wab wabVar = (wab) obj;
                wabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wabVar.invalidate();
                return;
            case 18:
                ck9 ck9Var = (ck9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) ck9Var.d;
                acb acbVar = (acb) arrayList.get(ck9Var.c);
                acbVar.n = floatValue5;
                acbVar.invalidate();
                int i = ck9Var.b;
                if (i != -1) {
                    acb acbVar2 = (acb) arrayList.get(i);
                    acbVar2.n = 1.0f - floatValue5;
                    acbVar2.invalidate();
                    return;
                }
                return;
            case 19:
                adb adbVar = (adb) obj;
                adbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adbVar.invalidate();
                adbVar.requestLayout();
                adbVar.L.requestLayout();
                return;
            case 20:
                feb febVar = (feb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                febVar.E = floatValue6;
                u1 u1Var = febVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(pl.T1(0.9f, 1.0f, febVar.E));
                u1Var.setScaleY(pl.T1(0.9f, 1.0f, febVar.E));
                febVar.b.invalidate();
                return;
            case 21:
                seb sebVar = (seb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sebVar.r = floatValue7;
                qic qicVar = sebVar.y;
                if (qicVar != null) {
                    qicVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                sebVar.a.invalidate();
                return;
            case 22:
                ((nfb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                ((pfb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 24:
                dkb dkbVar = (dkb) obj;
                dkbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.a.invalidate();
                return;
            case 25:
                lsb lsbVar = (lsb) obj;
                lsbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lsbVar.C.invalidate();
                return;
            case 26:
                mwb mwbVar = (mwb) obj;
                mwbVar.getClass();
                mwbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.z0.invalidate();
                mwbVar.E0.invalidate();
                mwbVar.T1.setAlpha(mwbVar.q1);
                mwbVar.S1.invalidate();
                mwbVar.X0();
                return;
            case 27:
                mwb mwbVar2 = ((bwb) obj).a;
                mwbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar2.z0.invalidate();
                mwbVar2.E0.invalidate();
                mwbVar2.T1.setAlpha(mwbVar2.q1);
                mwbVar2.S1.invalidate();
                mwbVar2.X0();
                return;
            case 28:
                owb owbVar = (owb) ((wn3) ((gb) obj).b).b;
                owbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owbVar.invalidate();
                return;
            default:
                wwb wwbVar = (wwb) obj;
                wwbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwbVar.invalidate();
                return;
        }
    }
}
