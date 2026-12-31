package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class mz implements Runnable {
    public final byte a;
    public final Object b;

    public mz(Object obj, byte b) {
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
                    ((tz) ((g0) obj).b).d();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                s12 s12Var = ((nz) obj).b;
                DialogInterface.OnDismissListener onDismissListener = s12Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(s12Var);
                }
                try {
                    s12Var.d();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 2:
                p00 p00Var = (p00) obj;
                p00Var.b2.setTranslationX(p00Var.a2.getAnimatedWidth() + pm.M(28.0f));
                return;
            case 3:
                ((g10) obj).onBackPressed();
                return;
            case 4:
                gk4 gk4Var = (gk4) obj;
                ((Context) gk4Var.c).unregisterReceiver((j10) gk4Var.d);
                return;
            case 5:
                j10 j10Var = (j10) obj;
                if (j10Var.c.b) {
                    j10Var.a.a.y1(3, false);
                    return;
                }
                return;
            case 6:
                ((o10) obj).q();
                return;
            case 7:
                ((d40) obj).n.q1.setVisibility(8);
                return;
            case 8:
                pb6 pb6Var = (pb6) obj;
                pb6Var.getClass();
                if (Thread.currentThread() == pb6Var.b) {
                    pb6Var.e(-1, new fz((byte) 5));
                    return;
                }
                return;
            case 9:
                ((w80) ((x80) obj).d).p1();
                return;
            case 10:
                yd0 yd0Var = (yd0) obj;
                if (!yd0Var.x) {
                    yd0Var.x = true;
                    ny9.d(new d(yd0Var, (byte) 13));
                    return;
                }
                return;
            case 11:
                xe0 xe0Var = (xe0) obj;
                xe0Var.b.j3.O(true);
                xe0Var.e0(true);
                return;
            case 12:
                bg0 bg0Var = (bg0) obj;
                new d2b(bg0Var.getContext(), bg0Var.b).show();
                return;
            case 13:
                rm0 rm0Var = (rm0) obj;
                rm0Var.o = true;
                rm0Var.d.invalidate();
                return;
            case 14:
                qm0 qm0Var = (qm0) obj;
                if (!qm0Var.a) {
                    rm0 rm0Var2 = qm0Var.d;
                    Bitmap[] bitmapArr = rm0Var2.g;
                    Canvas[] canvasArr = rm0Var2.h;
                    rm0Var2.g = rm0Var2.f;
                    rm0Var2.h = rm0Var2.i;
                    rm0Var2.f = bitmapArr;
                    rm0Var2.i = canvasArr;
                    rm0Var2.k = false;
                    i91 i91Var = rm0Var2.d;
                    if (i91Var != null) {
                        i91Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                nn0 nn0Var = ((sn0) obj).t;
                if (nn0Var != null) {
                    nn0Var.d();
                    return;
                }
                return;
            case 16:
                nn0 nn0Var2 = (nn0) obj;
                nn0Var2.o = (Bitmap) nn0Var2.n.c;
                nn0Var2.d();
                return;
            case 17:
                xn0 xn0Var = (xn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < xn0Var.a.getChildCount()) {
                        View childAt = xn0Var.a.getChildAt(i3);
                        xn0Var.a.getClass();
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
                xn0Var.a.j3.O(true);
                za zaVar = xn0Var.a;
                if (i2 >= 0) {
                    zaVar.i3.g1(i2, i);
                    return;
                } else {
                    zaVar.i3.g1(0, 0);
                    return;
                }
            case 18:
                gb gbVar = ((xn0) ((wn0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    return;
                }
                return;
            case 19:
                ((kp0) obj).a(null);
                return;
            case 20:
                ((np0) obj).a(null);
                return;
            case 21:
                ((i75) obj).a(Collections.EMPTY_LIST);
                return;
            case 22:
                ((wq0) obj).invalidateSelf();
                return;
            case 23:
                ((xq0) obj).invalidateSelf();
                return;
            case 24:
                ((zq0) obj).d();
                return;
            case 25:
                mr0 mr0Var = (mr0) obj;
                pm.r(mr0Var.e0);
                mr0Var.Q = false;
                mr0Var.invalidate();
                return;
            case 26:
                ((lr0) obj).invalidateSelf();
                return;
            case 27:
                qs0 qs0Var = (qs0) obj;
                rja rjaVar = qs0Var.J;
                f8b f8bVar = qs0Var.a;
                if (f8bVar == null) {
                    str = "";
                } else {
                    str = f8bVar.E;
                }
                rjaVar.a(str);
                return;
            case 28:
                ((at0) obj).g();
                return;
            default:
                ((bt0) obj).c();
                return;
        }
    }
}
