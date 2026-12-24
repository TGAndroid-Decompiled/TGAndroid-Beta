package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class h00 implements Runnable {
    public final byte a;
    public final Object b;

    public h00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        String str;
        byte b = this.a;
        int i2 = -1;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    ((o00) ((g0) obj).b).d();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                a52 a52Var = ((i00) obj).b;
                DialogInterface.OnDismissListener onDismissListener = a52Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(a52Var);
                }
                try {
                    a52Var.d();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 2:
                k10 k10Var = (k10) obj;
                k10Var.b2.setTranslationX(k10Var.a2.getAnimatedWidth() + cn.M(28.0f));
                return;
            case 3:
                ((c20) obj).onBackPressed();
                return;
            case 4:
                vq4 vq4Var = (vq4) obj;
                ((Context) vq4Var.b).unregisterReceiver((f20) vq4Var.c);
                return;
            case 5:
                f20 f20Var = (f20) obj;
                if (f20Var.c.a) {
                    f20Var.a.a.y1(3, false);
                    return;
                }
                return;
            case 6:
                ((k20) obj).p();
                return;
            case 7:
                ((z40) obj).n.q1.setVisibility(8);
                return;
            case 8:
                kl6 kl6Var = (kl6) obj;
                kl6Var.getClass();
                if (Thread.currentThread() == kl6Var.b) {
                    kl6Var.e(-1, new a00((byte) 5));
                    return;
                }
                return;
            case 9:
                ((t90) ((u90) obj).d).l();
                return;
            case 10:
                xe0 xe0Var = (xe0) obj;
                if (!xe0Var.x) {
                    xe0Var.x = true;
                    qca.d(new c(xe0Var, (byte) 13));
                    return;
                }
                return;
            case 11:
                xf0 xf0Var = (xf0) obj;
                xf0Var.b.j3.O(true);
                xf0Var.g0(true);
                return;
            case 12:
                dh0 dh0Var = (dh0) obj;
                new tib(dh0Var.getContext(), dh0Var.b).show();
                return;
            case 13:
                xn0 xn0Var = (xn0) obj;
                xn0Var.o = true;
                xn0Var.d.invalidate();
                return;
            case 14:
                wn0 wn0Var = (wn0) obj;
                if (!wn0Var.a) {
                    xn0 xn0Var2 = wn0Var.d;
                    Bitmap[] bitmapArr = xn0Var2.g;
                    Canvas[] canvasArr = xn0Var2.h;
                    xn0Var2.g = xn0Var2.f;
                    xn0Var2.h = xn0Var2.i;
                    xn0Var2.f = bitmapArr;
                    xn0Var2.i = canvasArr;
                    xn0Var2.k = false;
                    eb1 eb1Var = xn0Var2.d;
                    if (eb1Var != null) {
                        eb1Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                to0 to0Var = ((yo0) obj).t;
                if (to0Var != null) {
                    to0Var.d();
                    return;
                }
                return;
            case 16:
                to0 to0Var2 = (to0) obj;
                to0Var2.o = (Bitmap) to0Var2.n.c;
                to0Var2.d();
                return;
            case 17:
                dp0 dp0Var = (dp0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < dp0Var.a.getChildCount()) {
                        View childAt = dp0Var.a.getChildAt(i3);
                        dp0Var.a.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U < 0) {
                            i3++;
                            i2 = U;
                        } else {
                            i = childAt.getTop();
                            i2 = U;
                        }
                    } else {
                        i = 0;
                    }
                }
                dp0Var.a.j3.O(true);
                za zaVar = dp0Var.a;
                if (i2 >= 0) {
                    zaVar.i3.g1(i2, i);
                    return;
                } else {
                    zaVar.i3.g1(0, 0);
                    return;
                }
            case 18:
                gb gbVar = ((dp0) ((cp0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    return;
                }
                return;
            case 19:
                ((sq0) obj).a(null);
                return;
            case 20:
                ((vq0) obj).a(null);
                return;
            case 21:
                ((je5) obj).a(Collections.EMPTY_LIST);
                return;
            case 22:
                ((hs0) obj).invalidateSelf();
                return;
            case 23:
                ((is0) obj).invalidateSelf();
                return;
            case 24:
                ((ks0) obj).d();
                return;
            case 25:
                xs0 xs0Var = (xs0) obj;
                cn.r(xs0Var.e0);
                xs0Var.Q = false;
                xs0Var.invalidate();
                return;
            case 26:
                ((ws0) obj).invalidateSelf();
                return;
            case 27:
                du0 du0Var = (du0) obj;
                cza czaVar = du0Var.J;
                gpb gpbVar = du0Var.a;
                if (gpbVar == null) {
                    str = "";
                } else {
                    str = gpbVar.E;
                }
                czaVar.a(str);
                return;
            case 28:
                ((ou0) obj).f();
                return;
            default:
                ((pu0) obj).c();
                return;
        }
    }
}
