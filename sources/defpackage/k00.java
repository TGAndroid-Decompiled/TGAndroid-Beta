package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class k00 implements Runnable {
    public final byte a;
    public final Object b;

    public k00(Object obj, byte b) {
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
                ((r00) obj).onBackPressed();
                return;
            case 1:
                dl4 dl4Var = (dl4) obj;
                ((Context) dl4Var.b).unregisterReceiver((u00) dl4Var.c);
                return;
            case 2:
                u00 u00Var = (u00) obj;
                if (u00Var.c.a) {
                    u00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 3:
                ((z00) obj).o();
                return;
            case 4:
                ((k30) obj).n.n1.setVisibility(8);
                return;
            case 5:
                sc6 sc6Var = (sc6) obj;
                sc6Var.getClass();
                if (Thread.currentThread() == sc6Var.a) {
                    sc6Var.e(-1, new b10((byte) 3));
                    return;
                }
                return;
            case 6:
                ((c80) ((d80) obj).d).x();
                return;
            case 7:
                gd0 gd0Var = (gd0) obj;
                if (!gd0Var.x) {
                    gd0Var.x = true;
                    o1a.d(new c(gd0Var, (byte) 13));
                    return;
                }
                return;
            case 8:
                ge0 ge0Var = (ge0) obj;
                ge0Var.b.h3.O(true);
                ge0Var.Z(true);
                return;
            case 9:
                lf0 lf0Var = (lf0) obj;
                new r6b(lf0Var.getContext(), lf0Var.b).show();
                return;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                am0 am0Var = (am0) obj;
                am0Var.o = true;
                am0Var.d.invalidate();
                return;
            case 12:
                zl0 zl0Var = (zl0) obj;
                if (!zl0Var.a) {
                    am0 am0Var2 = zl0Var.d;
                    Bitmap[] bitmapArr = am0Var2.g;
                    Canvas[] canvasArr = am0Var2.h;
                    am0Var2.g = am0Var2.f;
                    am0Var2.h = am0Var2.i;
                    am0Var2.f = bitmapArr;
                    am0Var2.i = canvasArr;
                    am0Var2.k = false;
                    e91 e91Var = am0Var2.d;
                    if (e91Var != null) {
                        e91Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                wm0 wm0Var = ((bn0) obj).t;
                if (wm0Var != null) {
                    wm0Var.d();
                    return;
                }
                return;
            case 14:
                wm0 wm0Var2 = (wm0) obj;
                wm0Var2.o = (Bitmap) wm0Var2.n.c;
                wm0Var2.d();
                return;
            case 15:
                gn0 gn0Var = (gn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < gn0Var.a.getChildCount()) {
                        View childAt = gn0Var.a.getChildAt(i3);
                        gn0Var.a.getClass();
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
                gn0Var.a.h3.O(true);
                ya yaVar = gn0Var.a;
                if (i2 >= 0) {
                    yaVar.g3.g1(i2, i);
                    return;
                } else {
                    yaVar.g3.g1(0, 0);
                    return;
                }
            case 16:
                fb fbVar = ((gn0) ((fn0) obj).c).f;
                if (fbVar != null) {
                    fbVar.d();
                    return;
                }
                return;
            case 17:
                ((wo0) obj).a(null);
                return;
            case 18:
                ((zo0) obj).a(null);
                return;
            case 19:
                ((j75) obj).a(Collections.EMPTY_LIST);
                return;
            case 20:
                ((lq0) obj).invalidateSelf();
                return;
            case 21:
                ((mq0) obj).invalidateSelf();
                return;
            case 22:
                ((oq0) obj).d();
                return;
            case 23:
                br0 br0Var = (br0) obj;
                ul.r(br0Var.b0);
                br0Var.N = false;
                br0Var.invalidate();
                return;
            case 24:
                ((ar0) obj).invalidateSelf();
                return;
            case 25:
                js0 js0Var = (js0) obj;
                lna lnaVar = js0Var.a0;
                idb idbVar = js0Var.a;
                if (idbVar == null) {
                    str = "";
                } else {
                    str = idbVar.E;
                }
                lnaVar.a(str);
                return;
            case 26:
                ((vs0) obj).e();
                return;
            case 27:
            case 28:
                ((ws0) obj).c();
                return;
            default:
                ((xs0) obj).a();
                return;
        }
    }
}
