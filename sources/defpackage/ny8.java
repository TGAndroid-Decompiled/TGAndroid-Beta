package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class ny8 extends vj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public af0 g;
    public final oy8 h;

    public ny8(oy8 oy8Var, Context context, rv8 rv8Var) {
        this.h = oy8Var;
        this.e = context;
        this.g = rv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(goc gocVar, Object obj) {
        ly8 ly8Var = (ly8) obj;
        View view = ly8Var.b;
        if (view != null) {
            gocVar.removeView(view);
        }
        if (ly8Var.a) {
            return;
        }
        jy8 jy8Var = ly8Var.c;
        if (jy8Var.getImageReceiver().n0 != null) {
            Drawable t = jy8Var.getImageReceiver().t();
            if (t instanceof sm) {
                ((sm) t).w(jy8Var);
            }
        }
        jy8Var.setRoundRadius(0);
        gocVar.removeView(jy8Var);
        jy8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ly8) obj);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny8.e(goc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        ly8 ly8Var = (ly8) obj;
        if (ly8Var.a) {
            if (view == ly8Var.b) {
                return true;
            }
            return false;
        } else if (view == ly8Var.c) {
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
                ((af0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        oy8 oy8Var = this.h;
        int size2 = oy8Var.Y0.size();
        if (oy8Var.j1) {
            size2++;
        }
        ig7 ig7Var = oy8Var.T0;
        if (ig7Var == null) {
            size = 0;
        } else {
            size = ig7Var.b.size();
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
        oy8 oy8Var = this.h;
        int size = oy8Var.Y0.size();
        if (oy8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return oy8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
