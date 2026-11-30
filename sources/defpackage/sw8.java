package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class sw8 extends pi2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public de0 g;
    public final tw8 h;

    public sw8(tw8 tw8Var, Context context, wt8 wt8Var) {
        this.h = tw8Var;
        this.e = context;
        this.g = wt8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(emc emcVar, Object obj) {
        qw8 qw8Var = (qw8) obj;
        View view = qw8Var.b;
        if (view != null) {
            emcVar.removeView(view);
        }
        if (qw8Var.a) {
            return;
        }
        ow8 ow8Var = qw8Var.c;
        if (ow8Var.getImageReceiver().n0 != null) {
            Drawable t = ow8Var.getImageReceiver().t();
            if (t instanceof lm) {
                ((lm) t).w(ow8Var);
            }
        }
        ow8Var.setRoundRadius(0);
        emcVar.removeView(ow8Var);
        ow8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((qw8) obj);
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
    public final java.lang.Object e(defpackage.emc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw8.e(emc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        qw8 qw8Var = (qw8) obj;
        if (qw8Var.a) {
            if (view == qw8Var.b) {
                return true;
            }
            return false;
        } else if (view == qw8Var.c) {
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
        tw8 tw8Var = this.h;
        int size2 = tw8Var.Y0.size();
        if (tw8Var.j1) {
            size2++;
        }
        ne7 ne7Var = tw8Var.T0;
        if (ne7Var == null) {
            size = 0;
        } else {
            size = ne7Var.b.size();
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
        tw8 tw8Var = this.h;
        int size = tw8Var.Y0.size();
        if (tw8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return tw8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
