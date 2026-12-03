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
                qk4 qk4Var = (qk4) obj;
                ((Context) qk4Var.b).unregisterReceiver((p00) qk4Var.c);
                return;
            case 2:
                p00 p00Var = (p00) obj;
                if (p00Var.c.a) {
                    p00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 3:
                ((u00) obj).o();
                return;
            case 4:
                ((f30) obj).n.n1.setVisibility(8);
                return;
            case 5:
                dc6 dc6Var = (dc6) obj;
                dc6Var.getClass();
                if (Thread.currentThread() == dc6Var.a) {
                    dc6Var.e(-1, new w00((byte) 3));
                    return;
                }
                return;
            case 6:
                ((x70) ((y70) obj).d).Q();
                return;
            case 7:
                bd0 bd0Var = (bd0) obj;
                if (!bd0Var.x) {
                    bd0Var.x = true;
                    wz9.d(new c(bd0Var, (byte) 13));
                    return;
                }
                return;
            case 8:
                be0 be0Var = (be0) obj;
                be0Var.b.g3.O(true);
                be0Var.Z(true);
                return;
            case 9:
                gf0 gf0Var = (gf0) obj;
                new w4b(gf0Var.getContext(), gf0Var.b).show();
                return;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                ul0 ul0Var = (ul0) obj;
                ul0Var.o = true;
                ul0Var.d.invalidate();
                return;
            case 12:
                tl0 tl0Var = (tl0) obj;
                if (!tl0Var.a) {
                    ul0 ul0Var2 = tl0Var.d;
                    Bitmap[] bitmapArr = ul0Var2.g;
                    Canvas[] canvasArr = ul0Var2.h;
                    ul0Var2.g = ul0Var2.f;
                    ul0Var2.h = ul0Var2.i;
                    ul0Var2.f = bitmapArr;
                    ul0Var2.i = canvasArr;
                    ul0Var2.k = false;
                    z81 z81Var = ul0Var2.d;
                    if (z81Var != null) {
                        z81Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                rm0 rm0Var = ((wm0) obj).t;
                if (rm0Var != null) {
                    rm0Var.d();
                    return;
                }
                return;
            case 14:
                rm0 rm0Var2 = (rm0) obj;
                rm0Var2.o = (Bitmap) rm0Var2.n.c;
                rm0Var2.d();
                return;
            case 15:
                bn0 bn0Var = (bn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < bn0Var.a.getChildCount()) {
                        View childAt = bn0Var.a.getChildAt(i3);
                        bn0Var.a.getClass();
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
                bn0Var.a.g3.O(true);
                wa waVar = bn0Var.a;
                if (i2 >= 0) {
                    waVar.f3.g1(i2, i);
                    return;
                } else {
                    waVar.f3.g1(0, 0);
                    return;
                }
            case 16:
                db dbVar = ((bn0) ((an0) obj).c).f;
                if (dbVar != null) {
                    dbVar.d();
                    return;
                }
                return;
            case 17:
                ((ro0) obj).a(null);
                return;
            case 18:
                ((uo0) obj).a(null);
                return;
            case 19:
                ((v65) obj).a(Collections.EMPTY_LIST);
                return;
            case 20:
                ((gq0) obj).invalidateSelf();
                return;
            case 21:
                ((hq0) obj).invalidateSelf();
                return;
            case 22:
                ((jq0) obj).d();
                return;
            case 23:
                wq0 wq0Var = (wq0) obj;
                pl.r(wq0Var.b0);
                wq0Var.N = false;
                wq0Var.invalidate();
                return;
            case 24:
                ((vq0) obj).invalidateSelf();
                return;
            case 25:
                es0 es0Var = (es0) obj;
                rla rlaVar = es0Var.a0;
                kbb kbbVar = es0Var.a;
                if (kbbVar == null) {
                    str = "";
                } else {
                    str = kbbVar.E;
                }
                rlaVar.a(str);
                return;
            case 26:
                ((qs0) obj).f();
                return;
            case 27:
            case 28:
                ((rs0) obj).c();
                return;
            default:
                ((ss0) obj).a();
                return;
        }
    }
}
