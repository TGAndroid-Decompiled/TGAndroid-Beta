package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class dy8 extends pi2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public wf0 g;
    public final ey8 h;

    public dy8(ey8 ey8Var, Context context, ov8 ov8Var) {
        this.h = ey8Var;
        this.e = context;
        this.g = ov8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(erf erfVar, Object obj) {
        by8 by8Var = (by8) obj;
        View view = by8Var.b;
        if (view != null) {
            erfVar.removeView(view);
        }
        if (by8Var.a) {
            return;
        }
        zx8 zx8Var = by8Var.c;
        if (zx8Var.getImageReceiver().q0 != null) {
            Drawable s = zx8Var.getImageReceiver().s();
            if (s instanceof tn) {
                ((tn) s).w(zx8Var);
            }
        }
        zx8Var.setRoundRadius(0);
        erfVar.removeView(zx8Var);
        zx8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((by8) obj);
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
    public final java.lang.Object e(defpackage.erf r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy8.e(erf, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        by8 by8Var = (by8) obj;
        if (by8Var.a) {
            if (view == by8Var.b) {
                return true;
            }
            return false;
        } else if (view == by8Var.c) {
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
                ((wf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        ey8 ey8Var = this.h;
        int size2 = ey8Var.b1.size();
        if (ey8Var.m1) {
            size2++;
        }
        pf7 pf7Var = ey8Var.W0;
        if (pf7Var == null) {
            size = 0;
        } else {
            size = pf7Var.b.size();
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
        ey8 ey8Var = this.h;
        int size = ey8Var.b1.size();
        if (ey8Var.m1) {
            size++;
        }
        if (size >= 2) {
            return ey8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
