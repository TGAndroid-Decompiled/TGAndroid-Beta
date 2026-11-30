package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class hoa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public hoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        cwa cwaVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ioa ioaVar = (ioa) obj;
                ioaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioaVar.invalidate();
                return;
            case 1:
                opa opaVar = (opa) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                opaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (pqb.I.o()) {
                    gl.h(colorMatrix, (1.0f - opaVar.w) * (-0.3f));
                }
                opaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                kxa kxaVar = (kxa) obj;
                kxaVar.W2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxaVar.P1();
                return;
            case 3:
                ((jwa) obj).h.invalidate();
                return;
            case 4:
                dwa dwaVar = (dwa) obj;
                dwaVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dwaVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (cwaVar = dwaVar.I) != null && (z = cwaVar.l) && z) {
                    cwaVar.l = false;
                    cwaVar.b();
                }
                dwaVar.invalidate();
                return;
            case 5:
                ((sxa) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 6:
                zxa zxaVar = (zxa) obj;
                zxaVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zxaVar.invalidate();
                return;
            case 7:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg2 zg2Var = ((q1b) obj).c;
                zg2Var.setScaleX(floatValue3);
                zg2Var.setScaleY(floatValue3);
                return;
            case 8:
                p2b p2bVar = (p2b) obj;
                p2bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p2bVar.invalidate();
                return;
            case 9:
                u3b u3bVar = (u3b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3bVar.e.setAlpha(1.0f - floatValue4);
                pf0 pf0Var = u3bVar.b;
                pf0Var.A0.f = floatValue4;
                u3bVar.c.invalidate();
                pf0Var.invalidate();
                return;
            case 10:
                ((i5b) obj).G1(valueAnimator);
                return;
            case 11:
                o5b o5bVar = (o5b) obj;
                o5bVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5bVar.a();
                return;
            case 12:
                a6b a6bVar = (a6b) obj;
                a6bVar.getClass();
                a6bVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                r7b r7bVar = (r7b) obj;
                r7bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r7bVar.invalidate();
                return;
            case 14:
                bh9 bh9Var = (bh9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) bh9Var.d;
                v8b v8bVar = (v8b) arrayList.get(bh9Var.c);
                v8bVar.n = floatValue5;
                v8bVar.invalidate();
                int i = bh9Var.b;
                if (i != -1) {
                    v8b v8bVar2 = (v8b) arrayList.get(i);
                    v8bVar2.n = 1.0f - floatValue5;
                    v8bVar2.invalidate();
                    return;
                }
                return;
            case 15:
                u9b u9bVar = (u9b) obj;
                u9bVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9bVar.invalidate();
                u9bVar.requestLayout();
                u9bVar.L.requestLayout();
                return;
            case 16:
                abb abbVar = (abb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abbVar.E = floatValue6;
                u1 u1Var = abbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, abbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, abbVar.E));
                abbVar.b.invalidate();
                return;
            case 17:
                obb obbVar = (obb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                obbVar.r = floatValue7;
                gfc gfcVar = obbVar.y;
                if (gfcVar != null) {
                    gfcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                obbVar.a.invalidate();
                return;
            case 18:
                ((jcb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                ((lcb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                xgb xgbVar = (xgb) obj;
                xgbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgbVar.a.invalidate();
                return;
            case 21:
                cpb cpbVar = (cpb) obj;
                cpbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cpbVar.C.invalidate();
                return;
            case 22:
                ftb ftbVar = (ftb) obj;
                ftbVar.getClass();
                ftbVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ftbVar.z0.invalidate();
                ftbVar.E0.invalidate();
                ftbVar.T1.setAlpha(ftbVar.q1);
                ftbVar.S1.invalidate();
                ftbVar.W0();
                return;
            case 23:
                ftb ftbVar2 = ((usb) obj).a;
                ftbVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ftbVar2.z0.invalidate();
                ftbVar2.E0.invalidate();
                ftbVar2.T1.setAlpha(ftbVar2.q1);
                ftbVar2.S1.invalidate();
                ftbVar2.W0();
                return;
            case 24:
                htb htbVar = (htb) ((im3) ((fb) obj).b).b;
                htbVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                htbVar.invalidate();
                return;
            case 25:
                ptb ptbVar = (ptb) obj;
                ptbVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ptbVar.invalidate();
                return;
            case 26:
                rzb rzbVar = (rzb) obj;
                rzbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = rzbVar.a.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    int S = RecyclerView.S(rzbVar.a.getChildAt(i2));
                    int i3 = rzbVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        rzbVar.a.getChildAt(i2).setAlpha(rzbVar.F);
                    } else {
                        rzbVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                }
                return;
            case 27:
                l0c l0cVar = (l0c) obj;
                l0cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0cVar.invalidate();
                return;
            case 28:
                k2c k2cVar = (k2c) obj;
                k2cVar.getClass();
                k2cVar.V0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                g2c g2cVar = (g2c) obj;
                g2cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g2cVar.n0();
                return;
        }
    }
}
