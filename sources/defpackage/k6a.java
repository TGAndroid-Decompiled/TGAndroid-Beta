package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k6a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public k6a(Object obj, byte b) {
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
                n6a n6aVar = (n6a) obj;
                n6aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (n6aVar.W) {
                    n6aVar.R.invalidate();
                    return;
                }
                return;
            case 1:
                ((m8a) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                n8a n8aVar = (n8a) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.r = floatValue;
                View view = n8aVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    return;
                }
                lm3 lm3Var = n8aVar.d;
                if (lm3Var != null) {
                    lm3Var.invalidate();
                    return;
                }
                return;
            case 3:
                r9a r9aVar = (r9a) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r9aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                oje ojeVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(h63.g.getInterpolation(r9aVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = nm.s(r9aVar.P, i, itemsCount, 4.0f);
                    ojeVar.getChildAt(i).setTranslationY((1.0f - s) * nm.M(-12.0f));
                    ojeVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 4:
                ((eba) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                uba ubaVar = (uba) obj;
                ubaVar.r = ((Float) ubaVar.x.getAnimatedValue()).floatValue();
                ubaVar.invalidate();
                return;
            case 6:
                jca jcaVar = (jca) obj;
                jcaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcaVar.e.setTranslationY(((-jcaVar.d) + jcaVar.getMeasuredHeight()) - jcaVar.w);
                return;
            case 7:
                fga fgaVar = (fga) obj;
                fgaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fgaVar.invalidate();
                return;
            case 8:
                ((zja) obj).t0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                vla vlaVar = (vla) obj;
                rma rmaVar = vlaVar.b;
                rmaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rmaVar.l1.invalidate();
                vlaVar.invalidate();
                return;
            case 10:
                ((nx3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                uqa uqaVar = (uqa) obj;
                uqaVar.a1(uqaVar.getTabProgress());
                return;
            case 12:
                ((spa) obj).h.invalidate();
                return;
            case 13:
                xqa xqaVar = (xqa) obj;
                xqaVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xqaVar.invalidate();
                return;
            case 14:
                xta xtaVar = (xta) obj;
                xtaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xtaVar.invalidate();
                return;
            case 15:
                eva evaVar = (eva) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                evaVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (aje.I.o()) {
                    nm.h(colorMatrix, (1.0f - evaVar.w) * (-0.3f));
                }
                evaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 16:
                c3b c3bVar = (c3b) obj;
                c3bVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c3bVar.O1();
                return;
            case 17:
                ((b2b) obj).h.invalidate();
                return;
            case 18:
                v1b v1bVar = (v1b) obj;
                v1bVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1bVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (u1bVar = v1bVar.L) != null && (z = u1bVar.l) && z) {
                    u1bVar.l = false;
                    u1bVar.b();
                }
                v1bVar.invalidate();
                return;
            case 19:
                ((j3b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 20:
                q3b q3bVar = (q3b) obj;
                q3bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q3bVar.invalidate();
                return;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                li2 li2Var = ((g7b) obj).c;
                li2Var.setScaleX(floatValue5);
                li2Var.setScaleY(floatValue5);
                return;
            case 22:
                g8b g8bVar = (g8b) obj;
                g8bVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g8bVar.invalidate();
                return;
            case 23:
                k9b k9bVar = (k9b) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k9bVar.e.setAlpha(1.0f - floatValue6);
                nh0 nh0Var = k9bVar.b;
                nh0Var.D0.f = floatValue6;
                k9bVar.c.invalidate();
                nh0Var.invalidate();
                return;
            case 24:
                ((tab) obj).M1(valueAnimator);
                return;
            case 25:
                zab zabVar = (zab) obj;
                zabVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zabVar.a();
                return;
            case 26:
                mbb mbbVar = (mbb) obj;
                mbbVar.getClass();
                mbbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 27:
                cdb cdbVar = (cdb) obj;
                cdbVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cdbVar.invalidate();
                return;
            case 28:
                tm9 tm9Var = (tm9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) tm9Var.d;
                geb gebVar = (geb) arrayList.get(tm9Var.c);
                gebVar.n = floatValue7;
                gebVar.invalidate();
                int i2 = tm9Var.b;
                if (i2 != -1) {
                    geb gebVar2 = (geb) arrayList.get(i2);
                    gebVar2.n = 1.0f - floatValue7;
                    gebVar2.invalidate();
                    return;
                }
                return;
            default:
                ffb ffbVar = (ffb) obj;
                ffbVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ffbVar.invalidate();
                ffbVar.requestLayout();
                ffbVar.O.requestLayout();
                return;
        }
    }
}
