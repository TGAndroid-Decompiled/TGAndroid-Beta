package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class ka9 extends om2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public vg0 g;
    public final la9 h;

    public ka9(la9 la9Var, Context context, n79 n79Var) {
        this.h = la9Var;
        this.e = context;
        this.g = n79Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(poe poeVar, Object obj) {
        ia9 ia9Var = (ia9) obj;
        View view = ia9Var.b;
        if (view != null) {
            poeVar.removeView(view);
        }
        if (ia9Var.a) {
            return;
        }
        ga9 ga9Var = ia9Var.c;
        if (ga9Var.getImageReceiver().q0 != null) {
            Drawable s = ga9Var.getImageReceiver().s();
            if (s instanceof fo) {
                ((fo) s).w(ga9Var);
            }
        }
        ga9Var.setRoundRadius(0);
        poeVar.removeView(ga9Var);
        ga9Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ia9) obj);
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
    public final java.lang.Object e(defpackage.poe r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka9.e(poe, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        ia9 ia9Var = (ia9) obj;
        if (ia9Var.a) {
            if (view == ia9Var.b) {
                return true;
            }
            return false;
        } else if (view == ia9Var.c) {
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
                ((vg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        la9 la9Var = this.h;
        int size2 = la9Var.b1.size();
        if (la9Var.m1) {
            size2++;
        }
        tp7 tp7Var = la9Var.W0;
        if (tp7Var == null) {
            size = 0;
        } else {
            size = tp7Var.b.size();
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
        la9 la9Var = this.h;
        int size = la9Var.b1.size();
        if (la9Var.m1) {
            size++;
        }
        if (size >= 2) {
            return la9Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
