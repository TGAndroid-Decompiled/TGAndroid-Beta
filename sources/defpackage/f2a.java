package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class f2a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public f2a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        twa twaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i2a i2aVar = (i2a) obj;
                i2aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (i2aVar.W) {
                    i2aVar.R.invalidate();
                    return;
                }
                return;
            case 1:
                ((g4a) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                h4a h4aVar = (h4a) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h4aVar.r = floatValue;
                View view = h4aVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    return;
                }
                wk3 wk3Var = h4aVar.d;
                if (wk3Var != null) {
                    wk3Var.invalidate();
                    return;
                }
                return;
            case 3:
                m5a m5aVar = (m5a) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m5aVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = m5aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                nve nveVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(m5aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = pm.s(m5aVar.P, i, itemsCount, 4.0f);
                    nveVar.getChildAt(i).setTranslationY((1.0f - s) * pm.M(-12.0f));
                    nveVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 4:
                ((y6a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                n7a n7aVar = (n7a) obj;
                n7aVar.r = ((Float) n7aVar.x.getAnimatedValue()).floatValue();
                n7aVar.invalidate();
                return;
            case 6:
                b8a b8aVar = (b8a) obj;
                b8aVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b8aVar.e.setTranslationY(((-b8aVar.d) + b8aVar.getMeasuredHeight()) - b8aVar.w);
                return;
            case 7:
                sba sbaVar = (sba) obj;
                sbaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.invalidate();
                return;
            case 8:
                ((jfa) obj).s0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                gha ghaVar = (gha) obj;
                bia biaVar = ghaVar.b;
                biaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                biaVar.l1.invalidate();
                ghaVar.invalidate();
                return;
            case 10:
                ((xv3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                tla tlaVar = (tla) obj;
                tlaVar.a1(tlaVar.getTabProgress());
                return;
            case 12:
                ((wka) obj).h.invalidate();
                return;
            case 13:
                wla wlaVar = (wla) obj;
                wlaVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wlaVar.invalidate();
                return;
            case 14:
                apa apaVar = (apa) obj;
                apaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                apaVar.invalidate();
                return;
            case 15:
                hqa hqaVar = (hqa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hqaVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (ave.I.o()) {
                    pm.h(colorMatrix, (1.0f - hqaVar.w) * (-0.3f));
                }
                hqaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 16:
                zxa zxaVar = (zxa) obj;
                zxaVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zxaVar.P1();
                return;
            case 17:
                ((axa) obj).h.invalidate();
                return;
            case 18:
                uwa uwaVar = (uwa) obj;
                uwaVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uwaVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (twaVar = uwaVar.L) != null && (z = twaVar.l) && z) {
                    twaVar.l = false;
                    twaVar.b();
                }
                uwaVar.invalidate();
                return;
            case 19:
                ((gya) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 20:
                nya nyaVar = (nya) obj;
                nyaVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nyaVar.invalidate();
                return;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg2 zg2Var = ((b2b) obj).c;
                zg2Var.setScaleX(floatValue5);
                zg2Var.setScaleY(floatValue5);
                return;
            case 22:
                b3b b3bVar = (b3b) obj;
                b3bVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b3bVar.invalidate();
                return;
            case 23:
                f4b f4bVar = (f4b) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f4bVar.e.setAlpha(1.0f - floatValue6);
                hh0 hh0Var = f4bVar.b;
                hh0Var.D0.f = floatValue6;
                f4bVar.c.invalidate();
                hh0Var.invalidate();
                return;
            case 24:
                ((l5b) obj).M1(valueAnimator);
                return;
            case 25:
                r5b r5bVar = (r5b) obj;
                r5bVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5bVar.a();
                return;
            case 26:
                e6b e6bVar = (e6b) obj;
                e6bVar.getClass();
                e6bVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 27:
                s7b s7bVar = (s7b) obj;
                s7bVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s7bVar.invalidate();
                return;
            case 28:
                zi9 zi9Var = (zi9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) zi9Var.d;
                w8b w8bVar = (w8b) arrayList.get(zi9Var.c);
                w8bVar.n = floatValue7;
                w8bVar.invalidate();
                int i2 = zi9Var.b;
                if (i2 != -1) {
                    w8b w8bVar2 = (w8b) arrayList.get(i2);
                    w8bVar2.n = 1.0f - floatValue7;
                    w8bVar2.invalidate();
                    return;
                }
                return;
            default:
                u9b u9bVar = (u9b) obj;
                u9bVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9bVar.invalidate();
                u9bVar.requestLayout();
                u9bVar.O.requestLayout();
                return;
        }
    }
}
