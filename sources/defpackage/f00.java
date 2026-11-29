package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class f00 implements Runnable {
    public final byte a;
    public final Object b;

    public f00(Object obj, byte b) {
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
                ((m00) obj).onBackPressed();
                return;
            case 1:
                bj4 bj4Var = (bj4) obj;
                ((Context) bj4Var.b).unregisterReceiver((p00) bj4Var.c);
                return;
            case 2:
                p00 p00Var = (p00) obj;
                if (p00Var.c.a) {
                    p00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 3:
                ((u00) obj).m();
                return;
            case 4:
                ((h30) obj).n.r1.setVisibility(8);
                return;
            case 5:
                ca6 ca6Var = (ca6) obj;
                ca6Var.getClass();
                if (Thread.currentThread() == ca6Var.a) {
                    ca6Var.e(-1, new w00((byte) 3));
                    return;
                }
                return;
            case 6:
                ((z70) ((a80) obj).d).G();
                return;
            case 7:
                dd0 dd0Var = (dd0) obj;
                if (!dd0Var.x) {
                    dd0Var.x = true;
                    ex9.d(new c(dd0Var, (byte) 13));
                    return;
                }
                return;
            case 8:
                de0 de0Var = (de0) obj;
                de0Var.b.g3.O(true);
                de0Var.Z(true);
                return;
            case 9:
                if0 if0Var = (if0) obj;
                new y1b(if0Var.getContext(), if0Var.b).show();
                return;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                wl0 wl0Var = (wl0) obj;
                wl0Var.o = true;
                wl0Var.d.invalidate();
                return;
            case 12:
                vl0 vl0Var = (vl0) obj;
                if (!vl0Var.a) {
                    wl0 wl0Var2 = vl0Var.d;
                    Bitmap[] bitmapArr = wl0Var2.g;
                    Canvas[] canvasArr = wl0Var2.h;
                    wl0Var2.g = wl0Var2.f;
                    wl0Var2.h = wl0Var2.i;
                    wl0Var2.f = bitmapArr;
                    wl0Var2.i = canvasArr;
                    wl0Var2.k = false;
                    b91 b91Var = wl0Var2.d;
                    if (b91Var != null) {
                        b91Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                tm0 tm0Var = ((ym0) obj).t;
                if (tm0Var != null) {
                    tm0Var.d();
                    return;
                }
                return;
            case 14:
                tm0 tm0Var2 = (tm0) obj;
                tm0Var2.o = (Bitmap) tm0Var2.n.c;
                tm0Var2.d();
                return;
            case 15:
                dn0 dn0Var = (dn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < dn0Var.a.getChildCount()) {
                        View childAt = dn0Var.a.getChildAt(i3);
                        dn0Var.a.getClass();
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
                dn0Var.a.g3.O(true);
                wa waVar = dn0Var.a;
                if (i2 >= 0) {
                    waVar.f3.g1(i2, i);
                    return;
                } else {
                    waVar.f3.g1(0, 0);
                    return;
                }
            case 16:
                db dbVar = ((dn0) ((cn0) obj).c).f;
                if (dbVar != null) {
                    dbVar.d();
                    return;
                }
                return;
            case 17:
                ((to0) obj).a(null);
                return;
            case 18:
                ((wo0) obj).a(null);
                return;
            case 19:
                ((i45) obj).a(Collections.EMPTY_LIST);
                return;
            case 20:
                ((iq0) obj).invalidateSelf();
                return;
            case 21:
                ((jq0) obj).invalidateSelf();
                return;
            case 22:
                ((lq0) obj).d();
                return;
            case 23:
                yq0 yq0Var = (yq0) obj;
                hm.r(yq0Var.b0);
                yq0Var.N = false;
                yq0Var.invalidate();
                return;
            case 24:
                ((xq0) obj).invalidateSelf();
                return;
            case 25:
                gs0 gs0Var = (gs0) obj;
                wia wiaVar = gs0Var.a0;
                m8b m8bVar = gs0Var.a;
                if (m8bVar == null) {
                    str = "";
                } else {
                    str = m8bVar.E;
                }
                wiaVar.a(str);
                return;
            case 26:
                ((ss0) obj).e();
                return;
            case 27:
            case 28:
                ((ts0) obj).c();
                return;
            default:
                ((us0) obj).a();
                return;
        }
    }
}
