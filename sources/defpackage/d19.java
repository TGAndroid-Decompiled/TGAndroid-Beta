package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class d19 extends ek2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public lf0 g;
    public final e19 h;

    public d19(e19 e19Var, Context context, dy8 dy8Var) {
        this.h = e19Var;
        this.e = context;
        this.g = dy8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(mqc mqcVar, Object obj) {
        b19 b19Var = (b19) obj;
        View view = b19Var.b;
        if (view != null) {
            mqcVar.removeView(view);
        }
        if (b19Var.a) {
            return;
        }
        z09 z09Var = b19Var.c;
        if (z09Var.getImageReceiver().n0 != null) {
            Drawable t = z09Var.getImageReceiver().t();
            if (t instanceof en) {
                ((en) t).w(z09Var);
            }
        }
        z09Var.setRoundRadius(0);
        mqcVar.removeView(z09Var);
        z09Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((b19) obj);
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
    public final java.lang.Object e(defpackage.mqc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d19.e(mqc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        b19 b19Var = (b19) obj;
        if (b19Var.a) {
            if (view == b19Var.b) {
                return true;
            }
            return false;
        } else if (view == b19Var.c) {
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
        e19 e19Var = this.h;
        int size2 = e19Var.Y0.size();
        if (e19Var.j1) {
            size2++;
        }
        th7 th7Var = e19Var.T0;
        if (th7Var == null) {
            size = 0;
        } else {
            size = th7Var.b.size();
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
        e19 e19Var = this.h;
        int size = e19Var.Y0.size();
        if (e19Var.j1) {
            size++;
        }
        if (size >= 2) {
            return e19Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
