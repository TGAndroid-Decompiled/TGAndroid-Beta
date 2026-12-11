package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class tz implements Runnable {
    public final byte a;
    public final Object b;

    public tz(Object obj, byte b) {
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
                d00 d00Var = (d00) obj;
                d00Var.Y1.setTranslationX(d00Var.X1.getAnimatedWidth() + am.M(28.0f));
                return;
            case 1:
                ((v00) obj).onBackPressed();
                return;
            case 2:
                hl4 hl4Var = (hl4) obj;
                ((Context) hl4Var.b).unregisterReceiver((y00) hl4Var.c);
                return;
            case 3:
                y00 y00Var = (y00) obj;
                if (y00Var.c.a) {
                    y00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 4:
                ((d10) obj).o();
                return;
            case 5:
                ((o30) obj).n.n1.setVisibility(8);
                return;
            case 6:
                wd6 wd6Var = (wd6) obj;
                wd6Var.getClass();
                if (Thread.currentThread() == wd6Var.a) {
                    wd6Var.e(-1, new f10((byte) 3));
                    return;
                }
                return;
            case 7:
                ((h80) ((i80) obj).d).v();
                return;
            case 8:
                ld0 ld0Var = (ld0) obj;
                if (!ld0Var.x) {
                    ld0Var.x = true;
                    a2a.d(new c(ld0Var, (byte) 13));
                    return;
                }
                return;
            case 9:
                le0 le0Var = (le0) obj;
                le0Var.b.h3.O(true);
                le0Var.a0(true);
                return;
            case 10:
                qf0 qf0Var = (qf0) obj;
                new j7b(qf0Var.getContext(), qf0Var.b).show();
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
                    k91 k91Var = gm0Var2.d;
                    if (k91Var != null) {
                        k91Var.invalidate();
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
                mn0Var.a.h3.O(true);
                ya yaVar = mn0Var.a;
                if (i2 >= 0) {
                    yaVar.g3.g1(i2, i);
                    return;
                } else {
                    yaVar.g3.g1(0, 0);
                    return;
                }
            case 17:
                fb fbVar = ((mn0) ((ln0) obj).c).f;
                if (fbVar != null) {
                    fbVar.d();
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
                ((t75) obj).a(Collections.EMPTY_LIST);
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
                am.r(hr0Var.b0);
                hr0Var.N = false;
                hr0Var.invalidate();
                return;
            case 25:
                ((gr0) obj).invalidateSelf();
                return;
            case 26:
                ps0 ps0Var = (ps0) obj;
                zna znaVar = ps0Var.a0;
                zdb zdbVar = ps0Var.a;
                if (zdbVar == null) {
                    str = "";
                } else {
                    str = zdbVar.E;
                }
                znaVar.a(str);
                return;
            case 27:
                ((at0) obj).e();
                return;
            case 28:
            default:
                ((bt0) obj).c();
                return;
        }
    }
}
