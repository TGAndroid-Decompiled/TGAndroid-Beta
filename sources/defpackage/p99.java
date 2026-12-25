package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class p99 extends um2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public yg0 g;
    public final q99 h;

    public p99(q99 q99Var, Context context, t69 t69Var) {
        this.h = q99Var;
        this.e = context;
        this.g = t69Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(y3d y3dVar, Object obj) {
        n99 n99Var = (n99) obj;
        View view = n99Var.b;
        if (view != null) {
            y3dVar.removeView(view);
        }
        if (n99Var.a) {
            return;
        }
        l99 l99Var = n99Var.c;
        if (l99Var.getImageReceiver().q0 != null) {
            Drawable s = l99Var.getImageReceiver().s();
            if (s instanceof ho) {
                ((ho) s).w(l99Var);
            }
        }
        l99Var.setRoundRadius(0);
        y3dVar.removeView(l99Var);
        l99Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((n99) obj);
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
    public final java.lang.Object e(defpackage.y3d r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p99.e(y3d, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        n99 n99Var = (n99) obj;
        if (n99Var.a) {
            if (view == n99Var.b) {
                return true;
            }
            return false;
        } else if (view == n99Var.c) {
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
        q99 q99Var = this.h;
        int size2 = q99Var.b1.size();
        if (q99Var.m1) {
            size2++;
        }
        lp7 lp7Var = q99Var.W0;
        if (lp7Var == null) {
            size = 0;
        } else {
            size = lp7Var.b.size();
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
        q99 q99Var = this.h;
        int size = q99Var.b1.size();
        if (q99Var.m1) {
            size++;
        }
        if (size >= 2) {
            return q99Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
