package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class g29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final h29 h;

    public g29(h29 h29Var, Context context, dz8 dz8Var) {
        this.h = h29Var;
        this.e = context;
        this.g = dz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(fsc fscVar, Object obj) {
        e29 e29Var = (e29) obj;
        View view = e29Var.b;
        if (view != null) {
            fscVar.removeView(view);
        }
        if (e29Var.a) {
            return;
        }
        c29 c29Var = e29Var.c;
        if (c29Var.getImageReceiver().n0 != null) {
            Drawable t = c29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(c29Var);
            }
        }
        c29Var.setRoundRadius(0);
        fscVar.removeView(c29Var);
        c29Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((e29) obj);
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
    public final java.lang.Object e(defpackage.fsc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g29.e(fsc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        e29 e29Var = (e29) obj;
        if (e29Var.a) {
            if (view == e29Var.b) {
                return true;
            }
            return false;
        } else if (view == e29Var.c) {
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
        h29 h29Var = this.h;
        int size2 = h29Var.Y0.size();
        if (h29Var.j1) {
            size2++;
        }
        qi7 qi7Var = h29Var.T0;
        if (qi7Var == null) {
            size = 0;
        } else {
            size = qi7Var.b.size();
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
        h29 h29Var = this.h;
        int size = h29Var.Y0.size();
        if (h29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return h29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
