package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class nfa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public nfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        fcb fcbVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qfa qfaVar = (qfa) obj;
                qfaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (qfaVar.W) {
                    qfaVar.R.invalidate();
                    return;
                }
                return;
            case 1:
                ((nha) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                oha ohaVar = (oha) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohaVar.r = floatValue;
                View view = ohaVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    return;
                }
                qp3 qp3Var = ohaVar.d;
                if (qp3Var != null) {
                    qp3Var.invalidate();
                    return;
                }
                return;
            case 3:
                tia tiaVar = (tia) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tiaVar.P = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = tiaVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                r7c r7cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(k93.g.getInterpolation(tiaVar.P));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = cn.s(tiaVar.P, i, itemsCount, 4.0f);
                    r7cVar.getChildAt(i).setTranslationY((1.0f - s) * cn.M(-12.0f));
                    r7cVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 4:
                ((nka) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                ela elaVar = (ela) obj;
                elaVar.r = ((Float) elaVar.x.getAnimatedValue()).floatValue();
                elaVar.invalidate();
                return;
            case 6:
                tla tlaVar = (tla) obj;
                tlaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tlaVar.e.setTranslationY(((-tlaVar.d) + tlaVar.getMeasuredHeight()) - tlaVar.w);
                return;
            case 7:
                qpa qpaVar = (qpa) obj;
                qpaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpaVar.invalidate();
                return;
            case 8:
                ((rta) obj).s0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                nva nvaVar = (nva) obj;
                jwa jwaVar = nvaVar.b;
                jwaVar.o2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jwaVar.l1.invalidate();
                nvaVar.invalidate();
                return;
            case 10:
                ((r04) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                a1b a1bVar = (a1b) obj;
                a1bVar.Z0(a1bVar.getTabProgress());
                return;
            case 12:
                ((wza) obj).h.invalidate();
                return;
            case 13:
                d1b d1bVar = (d1b) obj;
                d1bVar.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1bVar.invalidate();
                return;
            case 14:
                g4b g4bVar = (g4b) obj;
                g4bVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g4bVar.invalidate();
                return;
            case 15:
                o5b o5bVar = (o5b) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5bVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (d7c.I.o()) {
                    cn.h(colorMatrix, (1.0f - o5bVar.w) * (-0.3f));
                }
                o5bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 16:
                ndb ndbVar = (ndb) obj;
                ndbVar.c3.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ndbVar.O1();
                return;
            case 17:
                ((mcb) obj).h.invalidate();
                return;
            case 18:
                gcb gcbVar = (gcb) obj;
                gcbVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gcbVar.I = floatValue4;
                if (floatValue4 >= 0.8f && (fcbVar = gcbVar.L) != null && (z = fcbVar.l) && z) {
                    fcbVar.l = false;
                    fcbVar.b();
                }
                gcbVar.invalidate();
                return;
            case 19:
                ((udb) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 20:
                beb bebVar = (beb) obj;
                bebVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bebVar.invalidate();
                return;
            case 21:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fl2 fl2Var = ((shb) obj).c;
                fl2Var.setScaleX(floatValue5);
                fl2Var.setScaleY(floatValue5);
                return;
            case 22:
                sib sibVar = (sib) obj;
                sibVar.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sibVar.invalidate();
                return;
            case 23:
                xjb xjbVar = (xjb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xjbVar.e.setAlpha(1.0f - floatValue6);
                ji0 ji0Var = xjbVar.b;
                ji0Var.D0.f = floatValue6;
                xjbVar.c.invalidate();
                ji0Var.invalidate();
                return;
            case 24:
                ((jlb) obj).M1(valueAnimator);
                return;
            case 25:
                plb plbVar = (plb) obj;
                plbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                plbVar.a();
                return;
            case 26:
                cmb cmbVar = (cmb) obj;
                cmbVar.getClass();
                cmbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 27:
                tnb tnbVar = (tnb) obj;
                tnbVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnbVar.invalidate();
                return;
            case 28:
                ev9 ev9Var = (ev9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) ev9Var.d;
                xob xobVar = (xob) arrayList.get(ev9Var.c);
                xobVar.n = floatValue7;
                xobVar.invalidate();
                int i2 = ev9Var.b;
                if (i2 != -1) {
                    xob xobVar2 = (xob) arrayList.get(i2);
                    xobVar2.n = 1.0f - floatValue7;
                    xobVar2.invalidate();
                    return;
                }
                return;
            default:
                xpb xpbVar = (xpb) obj;
                xpbVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpbVar.invalidate();
                xpbVar.requestLayout();
                xpbVar.O.requestLayout();
                return;
        }
    }
}
