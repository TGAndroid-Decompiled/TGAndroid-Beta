package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class rz implements Runnable {
    public final byte a;
    public final Object b;

    public rz(Object obj, byte b) {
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
                ((yz) obj).onBackPressed();
                return;
            case 1:
                wj4 wj4Var = (wj4) obj;
                ((Context) wj4Var.b).unregisterReceiver((b00) wj4Var.c);
                return;
            case 2:
                b00 b00Var = (b00) obj;
                if (b00Var.c.a) {
                    b00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 3:
                ((g00) obj).o();
                return;
            case 4:
                ((r20) obj).n.n1.setVisibility(8);
                return;
            case 5:
                ib6 ib6Var = (ib6) obj;
                ib6Var.getClass();
                if (Thread.currentThread() == ib6Var.a) {
                    ib6Var.e(-1, new i00((byte) 3));
                    return;
                }
                return;
            case 6:
                ((j70) ((k70) obj).d).G();
                return;
            case 7:
                nc0 nc0Var = (nc0) obj;
                if (!nc0Var.x) {
                    nc0Var.x = true;
                    fz9.d(new c(nc0Var, (byte) 13));
                    return;
                }
                return;
            case 8:
                nd0 nd0Var = (nd0) obj;
                nd0Var.b.g3.O(true);
                nd0Var.Y(true);
                return;
            case 9:
                se0 se0Var = (se0) obj;
                new c4b(se0Var.getContext(), se0Var.b).show();
                return;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                hl0 hl0Var = (hl0) obj;
                hl0Var.o = true;
                hl0Var.d.invalidate();
                return;
            case 12:
                gl0 gl0Var = (gl0) obj;
                if (!gl0Var.a) {
                    hl0 hl0Var2 = gl0Var.d;
                    Bitmap[] bitmapArr = hl0Var2.g;
                    Canvas[] canvasArr = hl0Var2.h;
                    hl0Var2.g = hl0Var2.f;
                    hl0Var2.h = hl0Var2.i;
                    hl0Var2.f = bitmapArr;
                    hl0Var2.i = canvasArr;
                    hl0Var2.k = false;
                    m81 m81Var = hl0Var2.d;
                    if (m81Var != null) {
                        m81Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                em0 em0Var = ((jm0) obj).t;
                if (em0Var != null) {
                    em0Var.d();
                    return;
                }
                return;
            case 14:
                em0 em0Var2 = (em0) obj;
                em0Var2.o = (Bitmap) em0Var2.n.c;
                em0Var2.d();
                return;
            case 15:
                om0 om0Var = (om0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < om0Var.a.getChildCount()) {
                        View childAt = om0Var.a.getChildAt(i3);
                        om0Var.a.getClass();
                        i2 = RecyclerView.S(childAt);
                        if (i2 < 0) {
                            i3++;
                        } else {
                            i = childAt.getTop();
                        }
                    } else {
                        i = 0;
                    }
                }
                om0Var.a.g3.O(true);
                va vaVar = om0Var.a;
                if (i2 >= 0) {
                    vaVar.f3.g1(i2, i);
                    return;
                } else {
                    vaVar.f3.g1(0, 0);
                    return;
                }
            case 16:
                cb cbVar = ((om0) ((nm0) obj).c).f;
                if (cbVar != null) {
                    cbVar.d();
                    return;
                }
                return;
            case 17:
                ((eo0) obj).a(null);
                return;
            case 18:
                ((ho0) obj).a(null);
                return;
            case 19:
                ((a65) obj).a(Collections.EMPTY_LIST);
                return;
            case 20:
                ((tp0) obj).invalidateSelf();
                return;
            case 21:
                ((up0) obj).invalidateSelf();
                return;
            case 22:
                ((wp0) obj).d();
                return;
            case 23:
                jq0 jq0Var = (jq0) obj;
                gl.r(jq0Var.b0);
                jq0Var.N = false;
                jq0Var.invalidate();
                return;
            case 24:
                ((iq0) obj).invalidateSelf();
                return;
            case 25:
                rr0 rr0Var = (rr0) obj;
                ala alaVar = rr0Var.a0;
                qab qabVar = rr0Var.a;
                if (qabVar == null) {
                    str = "";
                } else {
                    str = qabVar.E;
                }
                alaVar.a(str);
                return;
            case 26:
                ((ds0) obj).f();
                return;
            case 27:
            case 28:
                ((es0) obj).c();
                return;
            default:
                ((fs0) obj).a();
                return;
        }
    }
}
