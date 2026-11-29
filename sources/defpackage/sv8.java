package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class sv8 extends nj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public df0 g;
    public final tv8 h;

    public sv8(tv8 tv8Var, Context context, xs8 xs8Var) {
        this.h = tv8Var;
        this.e = context;
        this.g = xs8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(hlc hlcVar, Object obj) {
        qv8 qv8Var = (qv8) obj;
        View view = qv8Var.b;
        if (view != null) {
            hlcVar.removeView(view);
        }
        if (qv8Var.a) {
            return;
        }
        ov8 ov8Var = qv8Var.c;
        if (ov8Var.getImageReceiver().n0 != null) {
            Drawable t = ov8Var.getImageReceiver().t();
            if (t instanceof ln) {
                ((ln) t).w(ov8Var);
            }
        }
        ov8Var.setRoundRadius(0);
        hlcVar.removeView(ov8Var);
        ov8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((qv8) obj);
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
    public final java.lang.Object e(defpackage.hlc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv8.e(hlc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        qv8 qv8Var = (qv8) obj;
        if (qv8Var.a) {
            if (view == qv8Var.b) {
                return true;
            }
            return false;
        } else if (view == qv8Var.c) {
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
                ((df0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        tv8 tv8Var = this.h;
        int size2 = tv8Var.Y0.size();
        if (tv8Var.j1) {
            size2++;
        }
        he7 he7Var = tv8Var.T0;
        if (he7Var == null) {
            size = 0;
        } else {
            size = he7Var.b.size();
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
        tv8 tv8Var = this.h;
        int size = tv8Var.Y0.size();
        if (tv8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return tv8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
