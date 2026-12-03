package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class e00 implements Runnable {
    public final byte a;
    public final Object b;

    public e00(Object obj, byte b) {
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
                ((l00) obj).onBackPressed();
                return;
            case 1:
                pk4 pk4Var = (pk4) obj;
                ((Context) pk4Var.b).unregisterReceiver((o00) pk4Var.c);
                return;
            case 2:
                o00 o00Var = (o00) obj;
                if (o00Var.c.a) {
                    o00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 3:
                ((t00) obj).o();
                return;
            case 4:
                ((e30) obj).n.n1.setVisibility(8);
                return;
            case 5:
                bc6 bc6Var = (bc6) obj;
                bc6Var.getClass();
                if (Thread.currentThread() == bc6Var.a) {
                    bc6Var.e(-1, new v00((byte) 3));
                    return;
                }
                return;
            case 6:
                ((w70) ((x70) obj).d).Q();
                return;
            case 7:
                ad0 ad0Var = (ad0) obj;
                if (!ad0Var.x) {
                    ad0Var.x = true;
                    vz9.d(new c(ad0Var, (byte) 13));
                    return;
                }
                return;
            case 8:
                ae0 ae0Var = (ae0) obj;
                ae0Var.b.g3.O(true);
                ae0Var.Z(true);
                return;
            case 9:
                ff0 ff0Var = (ff0) obj;
                new v4b(ff0Var.getContext(), ff0Var.b).show();
                return;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                tl0 tl0Var = (tl0) obj;
                tl0Var.o = true;
                tl0Var.d.invalidate();
                return;
            case 12:
                sl0 sl0Var = (sl0) obj;
                if (!sl0Var.a) {
                    tl0 tl0Var2 = sl0Var.d;
                    Bitmap[] bitmapArr = tl0Var2.g;
                    Canvas[] canvasArr = tl0Var2.h;
                    tl0Var2.g = tl0Var2.f;
                    tl0Var2.h = tl0Var2.i;
                    tl0Var2.f = bitmapArr;
                    tl0Var2.i = canvasArr;
                    tl0Var2.k = false;
                    y81 y81Var = tl0Var2.d;
                    if (y81Var != null) {
                        y81Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                qm0 qm0Var = ((vm0) obj).t;
                if (qm0Var != null) {
                    qm0Var.d();
                    return;
                }
                return;
            case 14:
                qm0 qm0Var2 = (qm0) obj;
                qm0Var2.o = (Bitmap) qm0Var2.n.c;
                qm0Var2.d();
                return;
            case 15:
                an0 an0Var = (an0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < an0Var.a.getChildCount()) {
                        View childAt = an0Var.a.getChildAt(i3);
                        an0Var.a.getClass();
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
                an0Var.a.g3.O(true);
                wa waVar = an0Var.a;
                if (i2 >= 0) {
                    waVar.f3.g1(i2, i);
                    return;
                } else {
                    waVar.f3.g1(0, 0);
                    return;
                }
            case 16:
                db dbVar = ((an0) ((zm0) obj).c).f;
                if (dbVar != null) {
                    dbVar.d();
                    return;
                }
                return;
            case 17:
                ((qo0) obj).a(null);
                return;
            case 18:
                ((to0) obj).a(null);
                return;
            case 19:
                ((t65) obj).a(Collections.EMPTY_LIST);
                return;
            case 20:
                ((fq0) obj).invalidateSelf();
                return;
            case 21:
                ((gq0) obj).invalidateSelf();
                return;
            case 22:
                ((iq0) obj).d();
                return;
            case 23:
                vq0 vq0Var = (vq0) obj;
                ol.r(vq0Var.b0);
                vq0Var.N = false;
                vq0Var.invalidate();
                return;
            case 24:
                ((uq0) obj).invalidateSelf();
                return;
            case 25:
                ds0 ds0Var = (ds0) obj;
                pla plaVar = ds0Var.a0;
                jbb jbbVar = ds0Var.a;
                if (jbbVar == null) {
                    str = "";
                } else {
                    str = jbbVar.E;
                }
                plaVar.a(str);
                return;
            case 26:
                ((ps0) obj).f();
                return;
            case 27:
            case 28:
                ((qs0) obj).c();
                return;
            default:
                ((rs0) obj).a();
                return;
        }
    }
}
