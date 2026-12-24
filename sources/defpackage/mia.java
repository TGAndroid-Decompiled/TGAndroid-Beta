package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public mia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        edb edbVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((oia) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 1:
                pia piaVar = (pia) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                piaVar.r = floatValue;
                View view = piaVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    return;
                }
                sp3 sp3Var = piaVar.d;
                if (sp3Var != null) {
                    sp3Var.invalidate();
                    return;
                }
                return;
            case 2:
                tja tjaVar = (tja) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tjaVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tjaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                z8c z8cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(m93.g.getInterpolation(tjaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = cn.s(tjaVar.P, i, itemsCount, 4.0f);
                    z8cVar.getChildAt(i).setTranslationY((1.0f - s) * cn.M(-12.0f));
                    z8cVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 3:
                ((ola) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ema emaVar = (ema) obj;
                emaVar.r = ((Float) emaVar.x.getAnimatedValue()).floatValue();
                emaVar.invalidate();
                return;
            case 5:
                tma tmaVar = (tma) obj;
                tmaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmaVar.e.setTranslationY(((-tmaVar.d) + tmaVar.getMeasuredHeight()) - tmaVar.w);
                return;
            case 6:
                qqa qqaVar = (qqa) obj;
                qqaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqaVar.invalidate();
                return;
            case 7:
                ((rua) obj).s0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                nwa nwaVar = (nwa) obj;
                jxa jxaVar = nwaVar.b;
                jxaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jxaVar.l1.invalidate();
                nwaVar.invalidate();
                return;
            case 9:
                ((t04) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                a2b a2bVar = (a2b) obj;
                a2bVar.Z0(a2bVar.getTabProgress());
                return;
            case 11:
                ((w0b) obj).h.invalidate();
                return;
            case 12:
                d2b d2bVar = (d2b) obj;
                d2bVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2bVar.invalidate();
                return;
            case 13:
                g5b g5bVar = (g5b) obj;
                g5bVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g5bVar.invalidate();
                return;
            case 14:
                n6b n6bVar = (n6b) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n6bVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (l8c.I.o()) {
                    cn.h(colorMatrix, (1.0f - n6bVar.w) * (-0.3f));
                }
                n6bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 15:
                meb mebVar = (meb) obj;
                mebVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mebVar.O1();
                return;
            case 16:
                ((ldb) obj).h.invalidate();
                return;
            case 17:
                fdb fdbVar = (fdb) obj;
                fdbVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fdbVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (edbVar = fdbVar.L) != null && (z = edbVar.l) && z) {
                    edbVar.l = false;
                    edbVar.b();
                }
                fdbVar.invalidate();
                return;
            case 18:
                ((teb) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 19:
                afb afbVar = (afb) obj;
                afbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                afbVar.invalidate();
                return;
            case 20:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl2 hl2Var = ((rib) obj).c;
                hl2Var.setScaleX(floatValue5);
                hl2Var.setScaleY(floatValue5);
                return;
            case 21:
                rjb rjbVar = (rjb) obj;
                rjbVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rjbVar.invalidate();
                return;
            case 22:
                wkb wkbVar = (wkb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wkbVar.e.setAlpha(1.0f - floatValue6);
                ji0 ji0Var = wkbVar.b;
                ji0Var.D0.f = floatValue6;
                wkbVar.c.invalidate();
                ji0Var.invalidate();
                return;
            case 23:
                ((imb) obj).L1(valueAnimator);
                return;
            case 24:
                omb ombVar = (omb) obj;
                ombVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ombVar.a();
                return;
            case 25:
                bnb bnbVar = (bnb) obj;
                bnbVar.getClass();
                bnbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 26:
                sob sobVar = (sob) obj;
                sobVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sobVar.invalidate();
                return;
            case 27:
                ew9 ew9Var = (ew9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) ew9Var.d;
                xpb xpbVar = (xpb) arrayList.get(ew9Var.c);
                xpbVar.n = floatValue7;
                xpbVar.invalidate();
                int i2 = ew9Var.b;
                if (i2 != -1) {
                    xpb xpbVar2 = (xpb) arrayList.get(i2);
                    xpbVar2.n = 1.0f - floatValue7;
                    xpbVar2.invalidate();
                    return;
                }
                return;
            case 28:
                wqb wqbVar = (wqb) obj;
                wqbVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wqbVar.invalidate();
                wqbVar.requestLayout();
                wqbVar.O.requestLayout();
                return;
            default:
                ksb ksbVar = (ksb) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ksbVar.H = floatValue8;
                t1 t1Var = ksbVar.c;
                t1Var.setAlpha(floatValue8);
                t1Var.setScaleX(cn.V1(0.9f, 1.0f, ksbVar.H));
                t1Var.setScaleY(cn.V1(0.9f, 1.0f, ksbVar.H));
                ksbVar.b.invalidate();
                return;
        }
    }
}
