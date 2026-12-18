package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vha implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public vha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gbb gbbVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zga zgaVar = (zga) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zgaVar.r = floatValue;
                View view = zgaVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    return;
                }
                no3 no3Var = zgaVar.d;
                if (no3Var != null) {
                    no3Var.invalidate();
                    return;
                }
                return;
            case 1:
                eia eiaVar = (eia) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eiaVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = eiaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                y6c y6cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(i83.g.getInterpolation(eiaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = cm.s(eiaVar.P, i, itemsCount, 4.0f);
                    y6cVar.getChildAt(i).setTranslationY((1.0f - s) * cm.M(-12.0f));
                    y6cVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 2:
                ((vja) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                mka mkaVar = (mka) obj;
                mkaVar.r = ((Float) mkaVar.x.getAnimatedValue()).floatValue();
                mkaVar.invalidate();
                return;
            case 4:
                bla blaVar = (bla) obj;
                blaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                blaVar.e.setTranslationY(((-blaVar.d) + blaVar.getMeasuredHeight()) - blaVar.w);
                return;
            case 5:
                zoa zoaVar = (zoa) obj;
                zoaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zoaVar.invalidate();
                return;
            case 6:
                ((ata) obj).s0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                xua xuaVar = (xua) obj;
                tva tvaVar = xuaVar.b;
                tvaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tvaVar.l1.invalidate();
                xuaVar.invalidate();
                return;
            case 8:
                ((lz3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                m0b m0bVar = (m0b) obj;
                m0bVar.Y0(m0bVar.getTabProgress());
                return;
            case 10:
                ((hza) obj).h.invalidate();
                return;
            case 11:
                p0b p0bVar = (p0b) obj;
                p0bVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0bVar.invalidate();
                return;
            case 12:
                k3b k3bVar = (k3b) obj;
                k3bVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k3bVar.invalidate();
                return;
            case 13:
                q4b q4bVar = (q4b) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4bVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (j6c.I.o()) {
                    cm.h(colorMatrix, (1.0f - q4bVar.w) * (-0.3f));
                }
                q4bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 14:
                pcb pcbVar = (pcb) obj;
                pcbVar.a3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pcbVar.M1();
                return;
            case 15:
                ((obb) obj).h.invalidate();
                return;
            case 16:
                hbb hbbVar = (hbb) obj;
                hbbVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hbbVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (gbbVar = hbbVar.L) != null && (z = gbbVar.l) && z) {
                    gbbVar.l = false;
                    gbbVar.b();
                }
                hbbVar.invalidate();
                return;
            case 17:
                ((wcb) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 18:
                ddb ddbVar = (ddb) obj;
                ddbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ddbVar.invalidate();
                return;
            case 19:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek2 ek2Var = ((tgb) obj).c;
                ek2Var.setScaleX(floatValue5);
                ek2Var.setScaleY(floatValue5);
                return;
            case 20:
                thb thbVar = (thb) obj;
                thbVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                thbVar.invalidate();
                return;
            case 21:
                yib yibVar = (yib) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yibVar.e.setAlpha(1.0f - floatValue6);
                ih0 ih0Var = yibVar.b;
                ih0Var.D0.f = floatValue6;
                yibVar.c.invalidate();
                ih0Var.invalidate();
                return;
            case 22:
                ((lkb) obj).K1(valueAnimator);
                return;
            case 23:
                rkb rkbVar = (rkb) obj;
                rkbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rkbVar.a();
                return;
            case 24:
                dlb dlbVar = (dlb) obj;
                dlbVar.getClass();
                dlbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 25:
                vmb vmbVar = (vmb) obj;
                vmbVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vmbVar.invalidate();
                return;
            case 26:
                nu9 nu9Var = (nu9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) nu9Var.d;
                ynb ynbVar = (ynb) arrayList.get(nu9Var.c);
                ynbVar.n = floatValue7;
                ynbVar.invalidate();
                int i2 = nu9Var.b;
                if (i2 != -1) {
                    ynb ynbVar2 = (ynb) arrayList.get(i2);
                    ynbVar2.n = 1.0f - floatValue7;
                    ynbVar2.invalidate();
                    return;
                }
                return;
            case 27:
                yob yobVar = (yob) obj;
                yobVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yobVar.invalidate();
                yobVar.requestLayout();
                yobVar.O.requestLayout();
                return;
            case 28:
                iqb iqbVar = (iqb) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iqbVar.H = floatValue8;
                t1 t1Var = iqbVar.c;
                t1Var.setAlpha(floatValue8);
                t1Var.setScaleX(cm.U1(0.9f, 1.0f, iqbVar.H));
                t1Var.setScaleY(cm.U1(0.9f, 1.0f, iqbVar.H));
                iqbVar.b.invalidate();
                return;
            default:
                uqb uqbVar = (uqb) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uqbVar.r = floatValue9;
                yvc yvcVar = uqbVar.y;
                if (yvcVar != null) {
                    yvcVar.a(Float.valueOf(Utilities.i(floatValue9, 1.0f, -1.0f)));
                }
                uqbVar.a.invalidate();
                return;
        }
    }
}
