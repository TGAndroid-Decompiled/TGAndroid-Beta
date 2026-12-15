package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class daa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public daa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        j3b j3bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iaa iaaVar = (iaa) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iaaVar.M = floatValue;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = iaaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue);
                qyb qybVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(iaaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(iaaVar.M, i, itemsCount, 4.0f);
                    qybVar.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    qybVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 1:
                ((zba) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                pca pcaVar = (pca) obj;
                pcaVar.r = ((Float) pcaVar.x.getAnimatedValue()).floatValue();
                pcaVar.invalidate();
                return;
            case 3:
                eda edaVar = (eda) obj;
                edaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                edaVar.e.setTranslationY(((-edaVar.d) + edaVar.getMeasuredHeight()) - edaVar.w);
                return;
            case 4:
                cha chaVar = (cha) obj;
                chaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chaVar.invalidate();
                return;
            case 5:
                ((zka) obj).m0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                wma wmaVar = (wma) obj;
                tna tnaVar = wmaVar.b;
                tnaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnaVar.i1.invalidate();
                wmaVar.invalidate();
                return;
            case 7:
                ((xw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                qsa qsaVar = (qsa) obj;
                qsaVar.X0(qsaVar.getTabProgress());
                return;
            case 9:
                ((kra) obj).h.invalidate();
                return;
            case 10:
                tsa tsaVar = (tsa) obj;
                tsaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tsaVar.invalidate();
                return;
            case 11:
                mva mvaVar = (mva) obj;
                mvaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mvaVar.invalidate();
                return;
            case 12:
                rwa rwaVar = (rwa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwaVar.w = floatValue2;
                colorMatrix.setSaturation(floatValue2);
                if (cyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - rwaVar.w) * (-0.3f));
                }
                rwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 13:
                s4b s4bVar = (s4b) obj;
                s4bVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s4bVar.L1();
                return;
            case 14:
                ((q3b) obj).h.invalidate();
                return;
            case 15:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k3bVar.F = floatValue3;
                if (floatValue3 >= 0.8f && (j3bVar = k3bVar.I) != null && (z = j3bVar.l) && z) {
                    j3bVar.l = false;
                    j3bVar.b();
                }
                k3bVar.invalidate();
                return;
            case 16:
                ((z4b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                g5b g5bVar = (g5b) obj;
                g5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g5bVar.invalidate();
                return;
            case 18:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj2 bj2Var = ((w8b) obj).c;
                bj2Var.setScaleX(floatValue4);
                bj2Var.setScaleY(floatValue4);
                return;
            case 19:
                x9b x9bVar = (x9b) obj;
                x9bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9bVar.invalidate();
                return;
            case 20:
                cbb cbbVar = (cbb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbbVar.e.setAlpha(1.0f - floatValue5);
                xg0 xg0Var = cbbVar.b;
                xg0Var.A0.f = floatValue5;
                cbbVar.c.invalidate();
                xg0Var.invalidate();
                return;
            case 21:
                ((qcb) obj).K1(valueAnimator);
                return;
            case 22:
                wcb wcbVar = (wcb) obj;
                wcbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wcbVar.a();
                return;
            case 23:
                idb idbVar = (idb) obj;
                idbVar.getClass();
                idbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 24:
                afb afbVar = (afb) obj;
                afbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                afbVar.invalidate();
                return;
            case 25:
                mn9 mn9Var = (mn9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) mn9Var.d;
                egb egbVar = (egb) arrayList.get(mn9Var.c);
                egbVar.n = floatValue6;
                egbVar.invalidate();
                int i2 = mn9Var.b;
                if (i2 != -1) {
                    egb egbVar2 = (egb) arrayList.get(i2);
                    egbVar2.n = 1.0f - floatValue6;
                    egbVar2.invalidate();
                    return;
                }
                return;
            case 26:
                dhb dhbVar = (dhb) obj;
                dhbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dhbVar.invalidate();
                dhbVar.requestLayout();
                dhbVar.L.requestLayout();
                return;
            case 27:
                mib mibVar = (mib) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mibVar.E = floatValue7;
                u1 u1Var = mibVar.c;
                u1Var.setAlpha(floatValue7);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, mibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, mibVar.E));
                mibVar.b.invalidate();
                return;
            case 28:
                yib yibVar = (yib) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yibVar.r = floatValue8;
                xmc xmcVar = yibVar.y;
                if (xmcVar != null) {
                    xmcVar.a(Float.valueOf(Utilities.i(floatValue8, 1.0f, -1.0f)));
                }
                yibVar.a.invalidate();
                return;
            default:
                ((sjb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
