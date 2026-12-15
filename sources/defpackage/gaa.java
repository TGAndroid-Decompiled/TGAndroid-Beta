package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class gaa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        m3b m3bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                laa laaVar = (laa) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                laaVar.M = floatValue;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = laaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue);
                uyb uybVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(laaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(laaVar.M, i, itemsCount, 4.0f);
                    uybVar.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    uybVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 1:
                ((cca) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                sca scaVar = (sca) obj;
                scaVar.r = ((Float) scaVar.x.getAnimatedValue()).floatValue();
                scaVar.invalidate();
                return;
            case 3:
                hda hdaVar = (hda) obj;
                hdaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hdaVar.e.setTranslationY(((-hdaVar.d) + hdaVar.getMeasuredHeight()) - hdaVar.w);
                return;
            case 4:
                fha fhaVar = (fha) obj;
                fhaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fhaVar.invalidate();
                return;
            case 5:
                ((cla) obj).m0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                zma zmaVar = (zma) obj;
                wna wnaVar = zmaVar.b;
                wnaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wnaVar.i1.invalidate();
                zmaVar.invalidate();
                return;
            case 7:
                ((yw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                tsa tsaVar = (tsa) obj;
                tsaVar.X0(tsaVar.getTabProgress());
                return;
            case 9:
                ((nra) obj).h.invalidate();
                return;
            case 10:
                wsa wsaVar = (wsa) obj;
                wsaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wsaVar.invalidate();
                return;
            case 11:
                pva pvaVar = (pva) obj;
                pvaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pvaVar.invalidate();
                return;
            case 12:
                uwa uwaVar = (uwa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uwaVar.w = floatValue2;
                colorMatrix.setSaturation(floatValue2);
                if (gyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - uwaVar.w) * (-0.3f));
                }
                uwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 13:
                v4b v4bVar = (v4b) obj;
                v4bVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4bVar.L1();
                return;
            case 14:
                ((t3b) obj).h.invalidate();
                return;
            case 15:
                n3b n3bVar = (n3b) obj;
                n3bVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n3bVar.F = floatValue3;
                if (floatValue3 >= 0.8f && (m3bVar = n3bVar.I) != null && (z = m3bVar.l) && z) {
                    m3bVar.l = false;
                    m3bVar.b();
                }
                n3bVar.invalidate();
                return;
            case 16:
                ((c5b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 17:
                j5b j5bVar = (j5b) obj;
                j5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j5bVar.invalidate();
                return;
            case 18:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj2 bj2Var = ((a9b) obj).c;
                bj2Var.setScaleX(floatValue4);
                bj2Var.setScaleY(floatValue4);
                return;
            case 19:
                aab aabVar = (aab) obj;
                aabVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aabVar.invalidate();
                return;
            case 20:
                fbb fbbVar = (fbb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fbbVar.e.setAlpha(1.0f - floatValue5);
                xg0 xg0Var = fbbVar.b;
                xg0Var.A0.f = floatValue5;
                fbbVar.c.invalidate();
                xg0Var.invalidate();
                return;
            case 21:
                ((tcb) obj).K1(valueAnimator);
                return;
            case 22:
                zcb zcbVar = (zcb) obj;
                zcbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zcbVar.a();
                return;
            case 23:
                ldb ldbVar = (ldb) obj;
                ldbVar.getClass();
                ldbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 24:
                dfb dfbVar = (dfb) obj;
                dfbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dfbVar.invalidate();
                return;
            case 25:
                pn9 pn9Var = (pn9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) pn9Var.d;
                hgb hgbVar = (hgb) arrayList.get(pn9Var.c);
                hgbVar.n = floatValue6;
                hgbVar.invalidate();
                int i2 = pn9Var.b;
                if (i2 != -1) {
                    hgb hgbVar2 = (hgb) arrayList.get(i2);
                    hgbVar2.n = 1.0f - floatValue6;
                    hgbVar2.invalidate();
                    return;
                }
                return;
            case 26:
                ghb ghbVar = (ghb) obj;
                ghbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ghbVar.invalidate();
                ghbVar.requestLayout();
                ghbVar.L.requestLayout();
                return;
            case 27:
                rib ribVar = (rib) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ribVar.E = floatValue7;
                u1 u1Var = ribVar.c;
                u1Var.setAlpha(floatValue7);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, ribVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, ribVar.E));
                ribVar.b.invalidate();
                return;
            case 28:
                djb djbVar = (djb) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                djbVar.r = floatValue8;
                cnc cncVar = djbVar.y;
                if (cncVar != null) {
                    cncVar.a(Float.valueOf(Utilities.i(floatValue8, 1.0f, -1.0f)));
                }
                djbVar.a.invalidate();
                return;
            default:
                ((xjb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
