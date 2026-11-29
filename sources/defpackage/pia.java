package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public pia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        kwa kwaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uka) obj).h.invalidate();
                return;
            case 1:
                dma dmaVar = (dma) obj;
                dmaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dmaVar.invalidate();
                return;
            case 2:
                qoa qoaVar = (qoa) obj;
                qoaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qoaVar.invalidate();
                return;
            case 3:
                xpa xpaVar = (xpa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (brb.I.o()) {
                    hm.h(colorMatrix, (1.0f - xpaVar.w) * (-0.3f));
                }
                xpaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 4:
                sxa sxaVar = (sxa) obj;
                sxaVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sxaVar.P1();
                return;
            case 5:
                ((rwa) obj).h.invalidate();
                return;
            case 6:
                lwa lwaVar = (lwa) obj;
                lwaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (kwaVar = lwaVar.I) != null && (z = kwaVar.l) && z) {
                    kwaVar.l = false;
                    kwaVar.b();
                }
                lwaVar.invalidate();
                return;
            case 7:
                ((zxa) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 8:
                gya gyaVar = (gya) obj;
                gyaVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gyaVar.invalidate();
                return;
            case 9:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh2 yh2Var = ((w1b) obj).c;
                yh2Var.setScaleX(floatValue3);
                yh2Var.setScaleY(floatValue3);
                return;
            case 10:
                v2b v2bVar = (v2b) obj;
                v2bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v2bVar.invalidate();
                return;
            case 11:
                a4b a4bVar = (a4b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a4bVar.e.setAlpha(1.0f - floatValue4);
                pg0 pg0Var = a4bVar.b;
                pg0Var.A0.f = floatValue4;
                a4bVar.c.invalidate();
                pg0Var.invalidate();
                return;
            case 12:
                ((p5b) obj).F1(valueAnimator);
                return;
            case 13:
                v5b v5bVar = (v5b) obj;
                v5bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v5bVar.a();
                return;
            case 14:
                h6b h6bVar = (h6b) obj;
                h6bVar.getClass();
                h6bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 15:
                y7b y7bVar = (y7b) obj;
                y7bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7bVar.invalidate();
                return;
            case 16:
                d9b d9bVar = (d9b) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = d9bVar.a;
                c9b c9bVar = (c9b) arrayList.get(d9bVar.d);
                c9bVar.n = floatValue5;
                c9bVar.invalidate();
                int i = d9bVar.c;
                if (i != -1) {
                    c9b c9bVar2 = (c9b) arrayList.get(i);
                    c9bVar2.n = 1.0f - floatValue5;
                    c9bVar2.invalidate();
                    return;
                }
                return;
            case 17:
                dab dabVar = (dab) obj;
                dabVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dabVar.invalidate();
                dabVar.requestLayout();
                dabVar.L.requestLayout();
                return;
            case 18:
                ibb ibbVar = (ibb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ibbVar.E = floatValue6;
                u1 u1Var = ibbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(hm.R1(0.9f, 1.0f, ibbVar.E));
                u1Var.setScaleY(hm.R1(0.9f, 1.0f, ibbVar.E));
                ibbVar.b.invalidate();
                return;
            case 19:
                vbb vbbVar = (vbb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vbbVar.r = floatValue7;
                rfc rfcVar = vbbVar.y;
                if (rfcVar != null) {
                    rfcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                vbbVar.a.invalidate();
                return;
            case 20:
                ((rcb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                ((tcb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                hhb hhbVar = (hhb) obj;
                hhbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hhbVar.a.invalidate();
                return;
            case 23:
                opb opbVar = (opb) obj;
                opbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                opbVar.C.invalidate();
                return;
            case 24:
                stb stbVar = (stb) obj;
                stbVar.getClass();
                stbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                stbVar.z0.invalidate();
                stbVar.E0.invalidate();
                stbVar.T1.setAlpha(stbVar.q1);
                stbVar.S1.invalidate();
                stbVar.X0();
                return;
            case 25:
                stb stbVar2 = ((htb) obj).a;
                stbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                stbVar2.z0.invalidate();
                stbVar2.E0.invalidate();
                stbVar2.T1.setAlpha(stbVar2.q1);
                stbVar2.S1.invalidate();
                stbVar2.X0();
                return;
            case 26:
                utb utbVar = (utb) ((fn3) ((gb) obj).b).b;
                utbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                utbVar.invalidate();
                return;
            case 27:
                cub cubVar = (cub) obj;
                cubVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cubVar.invalidate();
                return;
            case 28:
                b0c b0cVar = (b0c) obj;
                b0cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = b0cVar.a.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    int S = RecyclerView.S(b0cVar.a.getChildAt(i2));
                    int i3 = b0cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        b0cVar.a.getChildAt(i2).setAlpha(b0cVar.F);
                    } else {
                        b0cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                }
                return;
            default:
                w0c w0cVar = (w0c) obj;
                w0cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0cVar.invalidate();
                return;
        }
    }
}
