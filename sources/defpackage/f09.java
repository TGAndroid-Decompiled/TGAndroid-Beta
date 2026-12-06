package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class f09 extends ak2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public gf0 g;
    public final g09 h;

    public f09(g09 g09Var, Context context, gx8 gx8Var) {
        this.h = g09Var;
        this.e = context;
        this.g = gx8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(cqc cqcVar, Object obj) {
        d09 d09Var = (d09) obj;
        View view = d09Var.b;
        if (view != null) {
            cqcVar.removeView(view);
        }
        if (d09Var.a) {
            return;
        }
        b09 b09Var = d09Var.c;
        if (b09Var.getImageReceiver().n0 != null) {
            Drawable t = b09Var.getImageReceiver().t();
            if (t instanceof ym) {
                ((ym) t).w(b09Var);
            }
        }
        b09Var.setRoundRadius(0);
        cqcVar.removeView(b09Var);
        b09Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((d09) obj);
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
    public final java.lang.Object e(defpackage.cqc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f09.e(cqc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        d09 d09Var = (d09) obj;
        if (d09Var.a) {
            if (view == d09Var.b) {
                return true;
            }
            return false;
        } else if (view == d09Var.c) {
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
                ((gf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        g09 g09Var = this.h;
        int size2 = g09Var.Y0.size();
        if (g09Var.j1) {
            size2++;
        }
        zg7 zg7Var = g09Var.T0;
        if (zg7Var == null) {
            size = 0;
        } else {
            size = zg7Var.b.size();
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
        g09 g09Var = this.h;
        int size = g09Var.Y0.size();
        if (g09Var.j1) {
            size++;
        }
        if (size >= 2) {
            return g09Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
