package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class k29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final l29 h;

    public k29(l29 l29Var, Context context, iz8 iz8Var) {
        this.h = l29Var;
        this.e = context;
        this.g = iz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(psc pscVar, Object obj) {
        i29 i29Var = (i29) obj;
        View view = i29Var.b;
        if (view != null) {
            pscVar.removeView(view);
        }
        if (i29Var.a) {
            return;
        }
        g29 g29Var = i29Var.c;
        if (g29Var.getImageReceiver().n0 != null) {
            Drawable t = g29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(g29Var);
            }
        }
        g29Var.setRoundRadius(0);
        pscVar.removeView(g29Var);
        g29Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((i29) obj);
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
    public final java.lang.Object e(defpackage.psc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k29.e(psc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        i29 i29Var = (i29) obj;
        if (i29Var.a) {
            if (view == i29Var.b) {
                return true;
            }
            return false;
        } else if (view == i29Var.c) {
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
        l29 l29Var = this.h;
        int size2 = l29Var.Y0.size();
        if (l29Var.j1) {
            size2++;
        }
        ui7 ui7Var = l29Var.T0;
        if (ui7Var == null) {
            size = 0;
        } else {
            size = ui7Var.b.size();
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
        l29 l29Var = this.h;
        int size = l29Var.Y0.size();
        if (l29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return l29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
