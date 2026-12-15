package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class m29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final n29 h;

    public m29(n29 n29Var, Context context, kz8 kz8Var) {
        this.h = n29Var;
        this.e = context;
        this.g = kz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(rsc rscVar, Object obj) {
        k29 k29Var = (k29) obj;
        View view = k29Var.b;
        if (view != null) {
            rscVar.removeView(view);
        }
        if (k29Var.a) {
            return;
        }
        i29 i29Var = k29Var.c;
        if (i29Var.getImageReceiver().n0 != null) {
            Drawable t = i29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(i29Var);
            }
        }
        i29Var.setRoundRadius(0);
        rscVar.removeView(i29Var);
        i29Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((k29) obj);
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
    public final java.lang.Object e(defpackage.rsc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m29.e(rsc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        k29 k29Var = (k29) obj;
        if (k29Var.a) {
            if (view == k29Var.b) {
                return true;
            }
            return false;
        } else if (view == k29Var.c) {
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
        n29 n29Var = this.h;
        int size2 = n29Var.Y0.size();
        if (n29Var.j1) {
            size2++;
        }
        wi7 wi7Var = n29Var.T0;
        if (wi7Var == null) {
            size = 0;
        } else {
            size = wi7Var.b.size();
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
        n29 n29Var = this.h;
        int size = n29Var.Y0.size();
        if (n29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return n29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
