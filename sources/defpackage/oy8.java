package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class oy8 extends wj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public bf0 g;
    public final py8 h;

    public oy8(py8 py8Var, Context context, rv8 rv8Var) {
        this.h = py8Var;
        this.e = context;
        this.g = rv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(goc gocVar, Object obj) {
        my8 my8Var = (my8) obj;
        View view = my8Var.b;
        if (view != null) {
            gocVar.removeView(view);
        }
        if (my8Var.a) {
            return;
        }
        ky8 ky8Var = my8Var.c;
        if (ky8Var.getImageReceiver().n0 != null) {
            Drawable t = ky8Var.getImageReceiver().t();
            if (t instanceof tm) {
                ((tm) t).w(ky8Var);
            }
        }
        ky8Var.setRoundRadius(0);
        gocVar.removeView(ky8Var);
        ky8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((my8) obj);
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
    public final java.lang.Object e(defpackage.goc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy8.e(goc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        my8 my8Var = (my8) obj;
        if (my8Var.a) {
            if (view == my8Var.b) {
                return true;
            }
            return false;
        } else if (view == my8Var.c) {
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
                ((bf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        py8 py8Var = this.h;
        int size2 = py8Var.Y0.size();
        if (py8Var.j1) {
            size2++;
        }
        jg7 jg7Var = py8Var.T0;
        if (jg7Var == null) {
            size = 0;
        } else {
            size = jg7Var.b.size();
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
        py8 py8Var = this.h;
        int size = py8Var.Y0.size();
        if (py8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return py8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
