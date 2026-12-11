package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class oaa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public oaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        u1b u1bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((saa) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                iba ibaVar = (iba) obj;
                ibaVar.r = ((Float) ibaVar.x.getAnimatedValue()).floatValue();
                ibaVar.invalidate();
                return;
            case 2:
                xba xbaVar = (xba) obj;
                xbaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xbaVar.e.setTranslationY(((-xbaVar.d) + xbaVar.getMeasuredHeight()) - xbaVar.w);
                return;
            case 3:
                ufa ufaVar = (ufa) obj;
                ufaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ufaVar.invalidate();
                return;
            case 4:
                ((mja) obj).m0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                jla jlaVar = (jla) obj;
                gma gmaVar = jlaVar.b;
                gmaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmaVar.i1.invalidate();
                jlaVar.invalidate();
                return;
            case 6:
                ((hw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                era eraVar = (era) obj;
                eraVar.X0(eraVar.getTabProgress());
                return;
            case 8:
                ((ypa) obj).h.invalidate();
                return;
            case 9:
                hra hraVar = (hra) obj;
                hraVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hraVar.invalidate();
                return;
            case 10:
                bua buaVar = (bua) obj;
                buaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                buaVar.invalidate();
                return;
            case 11:
                gva gvaVar = (gva) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (jwb.I.o()) {
                    am.h(colorMatrix, (1.0f - gvaVar.w) * (-0.3f));
                }
                gvaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 12:
                d3b d3bVar = (d3b) obj;
                d3bVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d3bVar.L1();
                return;
            case 13:
                ((b2b) obj).h.invalidate();
                return;
            case 14:
                v1b v1bVar = (v1b) obj;
                v1bVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1bVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (u1bVar = v1bVar.I) != null && (z = u1bVar.l) && z) {
                    u1bVar.l = false;
                    u1bVar.b();
                }
                v1bVar.invalidate();
                return;
            case 15:
                ((k3b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 16:
                r3b r3bVar = (r3b) obj;
                r3bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r3bVar.invalidate();
                return;
            case 17:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pi2 pi2Var = ((h7b) obj).c;
                pi2Var.setScaleX(floatValue3);
                pi2Var.setScaleY(floatValue3);
                return;
            case 18:
                h8b h8bVar = (h8b) obj;
                h8bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h8bVar.invalidate();
                return;
            case 19:
                m9b m9bVar = (m9b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m9bVar.e.setAlpha(1.0f - floatValue4);
                xg0 xg0Var = m9bVar.b;
                xg0Var.A0.f = floatValue4;
                m9bVar.c.invalidate();
                xg0Var.invalidate();
                return;
            case 20:
                ((abb) obj).K1(valueAnimator);
                return;
            case 21:
                gbb gbbVar = (gbb) obj;
                gbbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gbbVar.a();
                return;
            case 22:
                sbb sbbVar = (sbb) obj;
                sbbVar.getClass();
                sbbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                kdb kdbVar = (kdb) obj;
                kdbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kdbVar.invalidate();
                return;
            case 24:
                fm9 fm9Var = (fm9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) fm9Var.d;
                peb pebVar = (peb) arrayList.get(fm9Var.c);
                pebVar.n = floatValue5;
                pebVar.invalidate();
                int i = fm9Var.b;
                if (i != -1) {
                    peb pebVar2 = (peb) arrayList.get(i);
                    pebVar2.n = 1.0f - floatValue5;
                    pebVar2.invalidate();
                    return;
                }
                return;
            case 25:
                ofb ofbVar = (ofb) obj;
                ofbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ofbVar.invalidate();
                ofbVar.requestLayout();
                ofbVar.L.requestLayout();
                return;
            case 26:
                tgb tgbVar = (tgb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tgbVar.E = floatValue6;
                u1 u1Var = tgbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(am.U1(0.9f, 1.0f, tgbVar.E));
                u1Var.setScaleY(am.U1(0.9f, 1.0f, tgbVar.E));
                tgbVar.b.invalidate();
                return;
            case 27:
                fhb fhbVar = (fhb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fhbVar.r = floatValue7;
                xkc xkcVar = fhbVar.y;
                if (xkcVar != null) {
                    xkcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                fhbVar.a.invalidate();
                return;
            case 28:
                ((zhb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ((bib) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
