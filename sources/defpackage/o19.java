package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class o19 extends ek2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public lf0 g;
    public final p19 h;

    public o19(p19 p19Var, Context context, my8 my8Var) {
        this.h = p19Var;
        this.e = context;
        this.g = my8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(wqc wqcVar, Object obj) {
        l19 l19Var = (l19) obj;
        View view = l19Var.b;
        if (view != null) {
            wqcVar.removeView(view);
        }
        if (l19Var.a) {
            return;
        }
        j19 j19Var = l19Var.c;
        if (j19Var.getImageReceiver().n0 != null) {
            Drawable t = j19Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(j19Var);
            }
        }
        j19Var.setRoundRadius(0);
        wqcVar.removeView(j19Var);
        j19Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((l19) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    @Override
    public final java.lang.Object e(defpackage.wqc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o19.e(wqc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        l19 l19Var = (l19) obj;
        if (l19Var.a) {
            if (view == l19Var.b) {
                return true;
            }
            return false;
        } else if (view == l19Var.c) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void g() {
        ArrayList arrayList;
        int size;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((lf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        p19 p19Var = this.h;
        int size2 = p19Var.Y0.size();
        if (p19Var.j1) {
            size2++;
        }
        gi7 gi7Var = p19Var.T0;
        if (gi7Var == null) {
            size = 0;
        } else {
            size = gi7Var.b.size();
        }
        int max = Math.max(size, size2) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new Object());
            arrayList.add(null);
        }
        super.g();
    }

    @Override
    public final int j() {
        p19 p19Var = this.h;
        int size = p19Var.Y0.size();
        if (p19Var.j1) {
            size++;
        }
        if (size >= 2) {
            return p19Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
