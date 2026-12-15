package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class j29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final k29 h;

    public j29(k29 k29Var, Context context, hz8 hz8Var) {
        this.h = k29Var;
        this.e = context;
        this.g = hz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(nsc nscVar, Object obj) {
        h29 h29Var = (h29) obj;
        View view = h29Var.b;
        if (view != null) {
            nscVar.removeView(view);
        }
        if (h29Var.a) {
            return;
        }
        f29 f29Var = h29Var.c;
        if (f29Var.getImageReceiver().n0 != null) {
            Drawable t = f29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(f29Var);
            }
        }
        f29Var.setRoundRadius(0);
        nscVar.removeView(f29Var);
        f29Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((h29) obj);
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
    public final java.lang.Object e(defpackage.nsc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j29.e(nsc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        h29 h29Var = (h29) obj;
        if (h29Var.a) {
            if (view == h29Var.b) {
                return true;
            }
            return false;
        } else if (view == h29Var.c) {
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
                ((mf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        k29 k29Var = this.h;
        int size2 = k29Var.Y0.size();
        if (k29Var.j1) {
            size2++;
        }
        ti7 ti7Var = k29Var.T0;
        if (ti7Var == null) {
            size = 0;
        } else {
            size = ti7Var.b.size();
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
        k29 k29Var = this.h;
        int size = k29Var.Y0.size();
        if (k29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return k29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
