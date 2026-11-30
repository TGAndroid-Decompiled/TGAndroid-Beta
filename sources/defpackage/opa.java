package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class opa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public opa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kxa kxaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ppa ppaVar = (ppa) obj;
                ppaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ppaVar.invalidate();
                return;
            case 1:
                wqa wqaVar = (wqa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wqaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (xrb.I.o()) {
                    hl.h(colorMatrix, (1.0f - wqaVar.w) * (-0.3f));
                }
                wqaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                sya syaVar = (sya) obj;
                syaVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syaVar.P1();
                return;
            case 3:
                ((rxa) obj).h.invalidate();
                return;
            case 4:
                lxa lxaVar = (lxa) obj;
                lxaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lxaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (kxaVar = lxaVar.I) != null && (z = kxaVar.l) && z) {
                    kxaVar.l = false;
                    kxaVar.b();
                }
                lxaVar.invalidate();
                return;
            case 5:
                ((zya) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 6:
                gza gzaVar = (gza) obj;
                gzaVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gzaVar.invalidate();
                return;
            case 7:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah2 ah2Var = ((w2b) obj).c;
                ah2Var.setScaleX(floatValue3);
                ah2Var.setScaleY(floatValue3);
                return;
            case 8:
                v3b v3bVar = (v3b) obj;
                v3bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3bVar.invalidate();
                return;
            case 9:
                a5b a5bVar = (a5b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a5bVar.e.setAlpha(1.0f - floatValue4);
                pf0 pf0Var = a5bVar.b;
                pf0Var.A0.f = floatValue4;
                a5bVar.c.invalidate();
                pf0Var.invalidate();
                return;
            case 10:
                ((o6b) obj).G1(valueAnimator);
                return;
            case 11:
                u6b u6bVar = (u6b) obj;
                u6bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u6bVar.a();
                return;
            case 12:
                g7b g7bVar = (g7b) obj;
                g7bVar.getClass();
                g7bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                y8b y8bVar = (y8b) obj;
                y8bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8bVar.invalidate();
                return;
            case 14:
                ii9 ii9Var = (ii9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) ii9Var.d;
                cab cabVar = (cab) arrayList.get(ii9Var.c);
                cabVar.n = floatValue5;
                cabVar.invalidate();
                int i = ii9Var.b;
                if (i != -1) {
                    cab cabVar2 = (cab) arrayList.get(i);
                    cabVar2.n = 1.0f - floatValue5;
                    cabVar2.invalidate();
                    return;
                }
                return;
            case 15:
                bbb bbbVar = (bbb) obj;
                bbbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bbbVar.invalidate();
                bbbVar.requestLayout();
                bbbVar.L.requestLayout();
                return;
            case 16:
                icb icbVar = (icb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.E = floatValue6;
                u1 u1Var = icbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(hl.S1(0.9f, 1.0f, icbVar.E));
                u1Var.setScaleY(hl.S1(0.9f, 1.0f, icbVar.E));
                icbVar.b.invalidate();
                return;
            case 17:
                vcb vcbVar = (vcb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vcbVar.r = floatValue7;
                ngc ngcVar = vcbVar.y;
                if (ngcVar != null) {
                    ngcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                vcbVar.a.invalidate();
                return;
            case 18:
                ((pdb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                ((rdb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                eib eibVar = (eib) obj;
                eibVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eibVar.a.invalidate();
                return;
            case 21:
                kqb kqbVar = (kqb) obj;
                kqbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kqbVar.C.invalidate();
                return;
            case 22:
                nub nubVar = (nub) obj;
                nubVar.getClass();
                nubVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nubVar.z0.invalidate();
                nubVar.E0.invalidate();
                nubVar.T1.setAlpha(nubVar.q1);
                nubVar.S1.invalidate();
                nubVar.W0();
                return;
            case 23:
                nub nubVar2 = ((cub) obj).a;
                nubVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nubVar2.z0.invalidate();
                nubVar2.E0.invalidate();
                nubVar2.T1.setAlpha(nubVar2.q1);
                nubVar2.S1.invalidate();
                nubVar2.W0();
                return;
            case 24:
                pub pubVar = (pub) ((km3) ((gb) obj).b).b;
                pubVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pubVar.invalidate();
                return;
            case 25:
                xub xubVar = (xub) obj;
                xubVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xubVar.invalidate();
                return;
            case 26:
                y0c y0cVar = (y0c) obj;
                y0cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = y0cVar.a.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    int S = RecyclerView.S(y0cVar.a.getChildAt(i2));
                    int i3 = y0cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        y0cVar.a.getChildAt(i2).setAlpha(y0cVar.F);
                    } else {
                        y0cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                }
                return;
            case 27:
                s1c s1cVar = (s1c) obj;
                s1cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s1cVar.invalidate();
                return;
            case 28:
                r3c r3cVar = (r3c) obj;
                r3cVar.getClass();
                r3cVar.V0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                n3c n3cVar = (n3c) obj;
                n3cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n3cVar.o0();
                return;
        }
    }
}
