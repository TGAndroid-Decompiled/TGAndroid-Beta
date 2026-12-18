package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class e99 extends tl2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public xf0 g;
    public final f99 h;

    public e99(f99 f99Var, Context context, d69 d69Var) {
        this.h = f99Var;
        this.e = context;
        this.g = d69Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(z2d z2dVar, Object obj) {
        b99 b99Var = (b99) obj;
        View view = b99Var.b;
        if (view != null) {
            z2dVar.removeView(view);
        }
        if (b99Var.a) {
            return;
        }
        z89 z89Var = b99Var.c;
        if (z89Var.getImageReceiver().q0 != null) {
            Drawable s = z89Var.getImageReceiver().s();
            if (s instanceof gn) {
                ((gn) s).w(z89Var);
            }
        }
        z89Var.setRoundRadius(0);
        z2dVar.removeView(z89Var);
        z89Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((b99) obj);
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
    public final java.lang.Object e(defpackage.z2d r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e99.e(z2d, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        b99 b99Var = (b99) obj;
        if (b99Var.a) {
            if (view == b99Var.b) {
                return true;
            }
            return false;
        } else if (view == b99Var.c) {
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
                ((xf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        f99 f99Var = this.h;
        int size2 = f99Var.b1.size();
        if (f99Var.m1) {
            size2++;
        }
        no7 no7Var = f99Var.W0;
        if (no7Var == null) {
            size = 0;
        } else {
            size = no7Var.b.size();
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
        f99 f99Var = this.h;
        int size = f99Var.b1.size();
        if (f99Var.m1) {
            size++;
        }
        if (size >= 2) {
            return f99Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
