package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class my8 extends vj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public af0 g;
    public final ny8 h;

    public my8(ny8 ny8Var, Context context, qv8 qv8Var) {
        this.h = ny8Var;
        this.e = context;
        this.g = qv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(foc focVar, Object obj) {
        ky8 ky8Var = (ky8) obj;
        View view = ky8Var.b;
        if (view != null) {
            focVar.removeView(view);
        }
        if (ky8Var.a) {
            return;
        }
        iy8 iy8Var = ky8Var.c;
        if (iy8Var.getImageReceiver().n0 != null) {
            Drawable t = iy8Var.getImageReceiver().t();
            if (t instanceof sm) {
                ((sm) t).w(iy8Var);
            }
        }
        iy8Var.setRoundRadius(0);
        focVar.removeView(iy8Var);
        iy8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ky8) obj);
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
    public final java.lang.Object e(defpackage.foc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my8.e(foc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        ky8 ky8Var = (ky8) obj;
        if (ky8Var.a) {
            if (view == ky8Var.b) {
                return true;
            }
            return false;
        } else if (view == ky8Var.c) {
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
        ny8 ny8Var = this.h;
        int size2 = ny8Var.Y0.size();
        if (ny8Var.j1) {
            size2++;
        }
        hg7 hg7Var = ny8Var.T0;
        if (hg7Var == null) {
            size = 0;
        } else {
            size = hg7Var.b.size();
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
        ny8 ny8Var = this.h;
        int size = ny8Var.Y0.size();
        if (ny8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return ny8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
