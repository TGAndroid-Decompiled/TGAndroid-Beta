package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class i39 extends bk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public cg0 g;
    public final j39 h;

    public i39(j39 j39Var, Context context, p09 p09Var) {
        this.h = j39Var;
        this.e = context;
        this.g = p09Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(ajf ajfVar, Object obj) {
        f39 f39Var = (f39) obj;
        View view = f39Var.b;
        if (view != null) {
            ajfVar.removeView(view);
        }
        if (f39Var.a) {
            return;
        }
        d39 d39Var = f39Var.c;
        if (d39Var.getImageReceiver().q0 != null) {
            Drawable s = d39Var.getImageReceiver().s();
            if (s instanceof rn) {
                ((rn) s).w(d39Var);
            }
        }
        d39Var.setRoundRadius(0);
        ajfVar.removeView(d39Var);
        d39Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((f39) obj);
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
    public final java.lang.Object e(defpackage.ajf r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i39.e(ajf, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        f39 f39Var = (f39) obj;
        if (f39Var.a) {
            if (view == f39Var.b) {
                return true;
            }
            return false;
        } else if (view == f39Var.c) {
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
                ((cg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        j39 j39Var = this.h;
        int size2 = j39Var.b1.size();
        if (j39Var.m1) {
            size2++;
        }
        vj7 vj7Var = j39Var.W0;
        if (vj7Var == null) {
            size = 0;
        } else {
            size = vj7Var.b.size();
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
        j39 j39Var = this.h;
        int size = j39Var.b1.size();
        if (j39Var.m1) {
            size++;
        }
        if (size >= 2) {
            return j39Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
