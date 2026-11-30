package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class jv8 extends oi2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public de0 g;
    public final kv8 h;

    public jv8(kv8 kv8Var, Context context, ns8 ns8Var) {
        this.h = kv8Var;
        this.e = context;
        this.g = ns8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(wkc wkcVar, Object obj) {
        hv8 hv8Var = (hv8) obj;
        View view = hv8Var.b;
        if (view != null) {
            wkcVar.removeView(view);
        }
        if (hv8Var.a) {
            return;
        }
        fv8 fv8Var = hv8Var.c;
        if (fv8Var.getImageReceiver().n0 != null) {
            Drawable t = fv8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(fv8Var);
            }
        }
        fv8Var.setRoundRadius(0);
        wkcVar.removeView(fv8Var);
        fv8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((hv8) obj);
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
    public final java.lang.Object e(defpackage.wkc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv8.e(wkc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        hv8 hv8Var = (hv8) obj;
        if (hv8Var.a) {
            if (view == hv8Var.b) {
                return true;
            }
            return false;
        } else if (view == hv8Var.c) {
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
                ((de0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        kv8 kv8Var = this.h;
        int size2 = kv8Var.Y0.size();
        if (kv8Var.j1) {
            size2++;
        }
        ld7 ld7Var = kv8Var.T0;
        if (ld7Var == null) {
            size = 0;
        } else {
            size = ld7Var.b.size();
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
        kv8 kv8Var = this.h;
        int size = kv8Var.Y0.size();
        if (kv8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return kv8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
