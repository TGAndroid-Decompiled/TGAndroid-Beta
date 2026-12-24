package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class oa9 extends wm2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public yg0 g;
    public final pa9 h;

    public oa9(pa9 pa9Var, Context context, q79 q79Var) {
        this.h = pa9Var;
        this.e = context;
        this.g = q79Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(j5d j5dVar, Object obj) {
        ma9 ma9Var = (ma9) obj;
        View view = ma9Var.b;
        if (view != null) {
            j5dVar.removeView(view);
        }
        if (ma9Var.a) {
            return;
        }
        ka9 ka9Var = ma9Var.c;
        if (ka9Var.getImageReceiver().q0 != null) {
            Drawable s = ka9Var.getImageReceiver().s();
            if (s instanceof ho) {
                ((ho) s).w(ka9Var);
            }
        }
        ka9Var.setRoundRadius(0);
        j5dVar.removeView(ka9Var);
        ka9Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ma9) obj);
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
    public final java.lang.Object e(defpackage.j5d r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa9.e(j5d, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        ma9 ma9Var = (ma9) obj;
        if (ma9Var.a) {
            if (view == ma9Var.b) {
                return true;
            }
            return false;
        } else if (view == ma9Var.c) {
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
                ((yg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        pa9 pa9Var = this.h;
        int size2 = pa9Var.b1.size();
        if (pa9Var.m1) {
            size2++;
        }
        yp7 yp7Var = pa9Var.W0;
        if (yp7Var == null) {
            size = 0;
        } else {
            size = yp7Var.b.size();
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
        pa9 pa9Var = this.h;
        int size = pa9Var.b1.size();
        if (pa9Var.m1) {
            size++;
        }
        if (size >= 2) {
            return pa9Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
