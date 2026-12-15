package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class uz implements Runnable {
    public final byte a;
    public final Object b;

    public uz(Object obj, byte b) {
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
                e00 e00Var = (e00) obj;
                e00Var.Y1.setTranslationX(e00Var.X1.getAnimatedWidth() + bm.M(28.0f));
                return;
            case 1:
                ((w00) obj).onBackPressed();
                return;
            case 2:
                vl4 vl4Var = (vl4) obj;
                ((Context) vl4Var.b).unregisterReceiver((z00) vl4Var.c);
                return;
            case 3:
                z00 z00Var = (z00) obj;
                if (z00Var.c.a) {
                    z00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 4:
                ((e10) obj).o();
                return;
            case 5:
                ((o30) obj).n.n1.setVisibility(8);
                return;
            case 6:
                ue6 ue6Var = (ue6) obj;
                ue6Var.getClass();
                if (Thread.currentThread() == ue6Var.a) {
                    ue6Var.e(-1, new g10((byte) 3));
                    return;
                }
                return;
            case 7:
                ((i80) ((j80) obj).d).w();
                return;
            case 8:
                md0 md0Var = (md0) obj;
                if (!md0Var.x) {
                    md0Var.x = true;
                    j3a.d(new c(md0Var, (byte) 13));
                    return;
                }
                return;
            case 9:
                me0 me0Var = (me0) obj;
                me0Var.b.h3.O(true);
                me0Var.a0(true);
                return;
            case 10:
                rf0 rf0Var = (rf0) obj;
                new z8b(rf0Var.getContext(), rf0Var.b).show();
                return;
            case 11:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                gm0 gm0Var = (gm0) obj;
                gm0Var.o = true;
                gm0Var.d.invalidate();
                return;
            case 13:
                fm0 fm0Var = (fm0) obj;
                if (!fm0Var.a) {
                    gm0 gm0Var2 = fm0Var.d;
                    Bitmap[] bitmapArr = gm0Var2.g;
                    Canvas[] canvasArr = gm0Var2.h;
                    gm0Var2.g = gm0Var2.f;
                    gm0Var2.h = gm0Var2.i;
                    gm0Var2.f = bitmapArr;
                    gm0Var2.i = canvasArr;
                    gm0Var2.k = false;
                    n91 n91Var = gm0Var2.d;
                    if (n91Var != null) {
                        n91Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                cn0 cn0Var = ((hn0) obj).t;
                if (cn0Var != null) {
                    cn0Var.d();
                    return;
                }
                return;
            case 15:
                cn0 cn0Var2 = (cn0) obj;
                cn0Var2.o = (Bitmap) cn0Var2.n.c;
                cn0Var2.d();
                return;
            case 16:
                mn0 mn0Var = (mn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < mn0Var.a.getChildCount()) {
                        View childAt = mn0Var.a.getChildAt(i3);
                        mn0Var.a.getClass();
                        i2 = RecyclerView.T(childAt);
                        if (i2 < 0) {
                            i3++;
                        } else {
                            i = childAt.getTop();
                        }
                    } else {
                        i = 0;
                    }
                }
                mn0Var.a.h3.O(true);
                za zaVar = mn0Var.a;
                if (i2 >= 0) {
                    zaVar.g3.g1(i2, i);
                    return;
                } else {
                    zaVar.g3.g1(0, 0);
                    return;
                }
            case 17:
                gb gbVar = ((mn0) ((ln0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    return;
                }
                return;
            case 18:
                ((cp0) obj).a(null);
                return;
            case 19:
                ((fp0) obj).a(null);
                return;
            case 20:
                ((l85) obj).a(Collections.EMPTY_LIST);
                return;
            case 21:
                ((rq0) obj).invalidateSelf();
                return;
            case 22:
                ((sq0) obj).invalidateSelf();
                return;
            case 23:
                ((uq0) obj).d();
                return;
            case 24:
                hr0 hr0Var = (hr0) obj;
                bm.r(hr0Var.b0);
                hr0Var.N = false;
                hr0Var.invalidate();
                return;
            case 25:
                ((gr0) obj).invalidateSelf();
                return;
            case 26:
                ps0 ps0Var = (ps0) obj;
                kpa kpaVar = ps0Var.a0;
                ofb ofbVar = ps0Var.a;
                if (ofbVar == null) {
                    str = "";
                } else {
                    str = ofbVar.E;
                }
                kpaVar.a(str);
                return;
            case 27:
                ((at0) obj).f();
                return;
            case 28:
            default:
                ((bt0) obj).c();
                return;
        }
    }
}
