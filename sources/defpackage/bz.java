package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
public final class bz implements Runnable {
    public final byte a;
    public final Object b;

    public bz(Object obj, byte b) {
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
                f32 f32Var = ((cz) obj).b;
                DialogInterface.OnDismissListener onDismissListener = f32Var.R;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(f32Var);
                }
                try {
                    f32Var.d();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                e00 e00Var = (e00) obj;
                e00Var.Y1.setTranslationX(e00Var.X1.getAnimatedWidth() + bm.M(28.0f));
                return;
            case 2:
                ((w00) obj).onBackPressed();
                return;
            case 3:
                hl4 hl4Var = (hl4) obj;
                ((Context) hl4Var.b).unregisterReceiver((z00) hl4Var.c);
                return;
            case 4:
                z00 z00Var = (z00) obj;
                if (z00Var.c.a) {
                    z00Var.a.a.v1(3, false);
                    return;
                }
                return;
            case 5:
                ((e10) obj).o();
                return;
            case 6:
                ((p30) obj).n.n1.setVisibility(8);
                return;
            case 7:
                xd6 xd6Var = (xd6) obj;
                xd6Var.getClass();
                if (Thread.currentThread() == xd6Var.a) {
                    xd6Var.e(-1, new g10((byte) 3));
                    return;
                }
                return;
            case 8:
                ((h80) ((i80) obj).d).B();
                return;
            case 9:
                ld0 ld0Var = (ld0) obj;
                if (!ld0Var.x) {
                    ld0Var.x = true;
                    j2a.d(new c(ld0Var, (byte) 13));
                    return;
                }
                return;
            case 10:
                le0 le0Var = (le0) obj;
                le0Var.b.h3.O(true);
                le0Var.Z(true);
                return;
            case 11:
                qf0 qf0Var = (qf0) obj;
                new o7b(qf0Var.getContext(), qf0Var.b).show();
                return;
            case 12:
                try {
                    ((Bitmap) obj).recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                fm0 fm0Var = (fm0) obj;
                fm0Var.o = true;
                fm0Var.d.invalidate();
                return;
            case 14:
                em0 em0Var = (em0) obj;
                if (!em0Var.a) {
                    fm0 fm0Var2 = em0Var.d;
                    Bitmap[] bitmapArr = fm0Var2.g;
                    Canvas[] canvasArr = fm0Var2.h;
                    fm0Var2.g = fm0Var2.f;
                    fm0Var2.h = fm0Var2.i;
                    fm0Var2.f = bitmapArr;
                    fm0Var2.i = canvasArr;
                    fm0Var2.k = false;
                    k91 k91Var = fm0Var2.d;
                    if (k91Var != null) {
                        k91Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                bn0 bn0Var = ((gn0) obj).t;
                if (bn0Var != null) {
                    bn0Var.d();
                    return;
                }
                return;
            case 16:
                bn0 bn0Var2 = (bn0) obj;
                bn0Var2.o = (Bitmap) bn0Var2.n.c;
                bn0Var2.d();
                return;
            case 17:
                ln0 ln0Var = (ln0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < ln0Var.a.getChildCount()) {
                        View childAt = ln0Var.a.getChildAt(i3);
                        ln0Var.a.getClass();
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
                ln0Var.a.h3.O(true);
                za zaVar = ln0Var.a;
                if (i2 >= 0) {
                    zaVar.g3.g1(i2, i);
                    return;
                } else {
                    zaVar.g3.g1(0, 0);
                    return;
                }
            case 18:
                gb gbVar = ((ln0) ((kn0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    return;
                }
                return;
            case 19:
                ((bp0) obj).a(null);
                return;
            case 20:
                ((ep0) obj).a(null);
                return;
            case 21:
                ((u75) obj).a(Collections.EMPTY_LIST);
                return;
            case 22:
                ((qq0) obj).invalidateSelf();
                return;
            case 23:
                ((rq0) obj).invalidateSelf();
                return;
            case 24:
                ((tq0) obj).d();
                return;
            case 25:
                gr0 gr0Var = (gr0) obj;
                bm.r(gr0Var.b0);
                gr0Var.N = false;
                gr0Var.invalidate();
                return;
            case 26:
                ((fr0) obj).invalidateSelf();
                return;
            case 27:
                os0 os0Var = (os0) obj;
                foa foaVar = os0Var.a0;
                eeb eebVar = os0Var.a;
                if (eebVar == null) {
                    str = "";
                } else {
                    str = eebVar.E;
                }
                foaVar.a(str);
                return;
            case 28:
                ((at0) obj).e();
                return;
            default:
                ((bt0) obj).c();
                return;
        }
    }
}
