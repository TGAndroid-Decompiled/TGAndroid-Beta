package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class bca implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public bca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        g5b g5bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fca fcaVar = (fca) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fcaVar.M = floatValue;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = fcaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue);
                d1c d1cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a73.g.getInterpolation(fcaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(fcaVar.M, i, itemsCount, 4.0f);
                    d1cVar.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    d1cVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 1:
                ((xda) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                oea oeaVar = (oea) obj;
                oeaVar.r = ((Float) oeaVar.x.getAnimatedValue()).floatValue();
                oeaVar.invalidate();
                return;
            case 3:
                dfa dfaVar = (dfa) obj;
                dfaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dfaVar.e.setTranslationY(((-dfaVar.d) + dfaVar.getMeasuredHeight()) - dfaVar.w);
                return;
            case 4:
                bja bjaVar = (bja) obj;
                bjaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjaVar.invalidate();
                return;
            case 5:
                ((bna) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                xoa xoaVar = (xoa) obj;
                tpa tpaVar = xoaVar.b;
                tpaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tpaVar.i1.invalidate();
                xoaVar.invalidate();
                return;
            case 7:
                ((zw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                kua kuaVar = (kua) obj;
                kuaVar.Z0(kuaVar.getTabProgress());
                return;
            case 9:
                ((gta) obj).h.invalidate();
                return;
            case 10:
                nua nuaVar = (nua) obj;
                nuaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nuaVar.invalidate();
                return;
            case 11:
                oxa oxaVar = (oxa) obj;
                oxaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxaVar.invalidate();
                return;
            case 12:
                tya tyaVar = (tya) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tyaVar.w = floatValue2;
                colorMatrix.setSaturation(floatValue2);
                if (p0c.I.o()) {
                    bm.h(colorMatrix, (1.0f - tyaVar.w) * (-0.3f));
                }
                tyaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 13:
                o6b o6bVar = (o6b) obj;
                o6bVar.Z2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o6bVar.O1();
                return;
            case 14:
                ((n5b) obj).h.invalidate();
                return;
            case 15:
                h5b h5bVar = (h5b) obj;
                h5bVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h5bVar.F = floatValue3;
                if (floatValue3 >= 0.8f && (g5bVar = h5bVar.I) != null && (z = g5bVar.l) && z) {
                    g5bVar.l = false;
                    g5bVar.b();
                }
                h5bVar.invalidate();
                return;
            case 16:
                ((v6b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                d7b d7bVar = (d7b) obj;
                d7bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d7bVar.invalidate();
                return;
            case 18:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj2 bj2Var = ((tab) obj).c;
                bj2Var.setScaleX(floatValue4);
                bj2Var.setScaleY(floatValue4);
                return;
            case 19:
                tbb tbbVar = (tbb) obj;
                tbbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tbbVar.invalidate();
                return;
            case 20:
                zcb zcbVar = (zcb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zcbVar.e.setAlpha(1.0f - floatValue5);
                xg0 xg0Var = zcbVar.b;
                xg0Var.A0.f = floatValue5;
                zcbVar.c.invalidate();
                xg0Var.invalidate();
                return;
            case 21:
                ((neb) obj).L1(valueAnimator);
                return;
            case 22:
                teb tebVar = (teb) obj;
                tebVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tebVar.a();
                return;
            case 23:
                gfb gfbVar = (gfb) obj;
                gfbVar.getClass();
                gfbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 24:
                xgb xgbVar = (xgb) obj;
                xgbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgbVar.invalidate();
                return;
            case 25:
                lp9 lp9Var = (lp9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) lp9Var.d;
                bib bibVar = (bib) arrayList.get(lp9Var.c);
                bibVar.n = floatValue6;
                bibVar.invalidate();
                int i2 = lp9Var.b;
                if (i2 != -1) {
                    bib bibVar2 = (bib) arrayList.get(i2);
                    bibVar2.n = 1.0f - floatValue6;
                    bibVar2.invalidate();
                    return;
                }
                return;
            case 26:
                ajb ajbVar = (ajb) obj;
                ajbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ajbVar.invalidate();
                ajbVar.requestLayout();
                ajbVar.L.requestLayout();
                return;
            case 27:
                pkb pkbVar = (pkb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pkbVar.E = floatValue7;
                u1 u1Var = pkbVar.c;
                u1Var.setAlpha(floatValue7);
                u1Var.setScaleX(bm.V1(0.9f, 1.0f, pkbVar.E));
                u1Var.setScaleY(bm.V1(0.9f, 1.0f, pkbVar.E));
                pkbVar.b.invalidate();
                return;
            case 28:
                blb blbVar = (blb) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                blbVar.r = floatValue8;
                cqc cqcVar = blbVar.y;
                if (cqcVar != null) {
                    cqcVar.a(Float.valueOf(Utilities.i(floatValue8, 1.0f, -1.0f)));
                }
                blbVar.a.invalidate();
                return;
            default:
                ((vlb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
