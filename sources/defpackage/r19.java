package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class r19 extends ak2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public cg0 g;
    public final s19 h;

    public r19(s19 s19Var, Context context, yy8 yy8Var) {
        this.h = s19Var;
        this.e = context;
        this.g = yy8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(dff dffVar, Object obj) {
        o19 o19Var = (o19) obj;
        View view = o19Var.b;
        if (view != null) {
            dffVar.removeView(view);
        }
        if (o19Var.a) {
            return;
        }
        m19 m19Var = o19Var.c;
        if (m19Var.getImageReceiver().q0 != null) {
            Drawable s = m19Var.getImageReceiver().s();
            if (s instanceof rn) {
                ((rn) s).w(m19Var);
            }
        }
        m19Var.setRoundRadius(0);
        dffVar.removeView(m19Var);
        m19Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((o19) obj);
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
    public final java.lang.Object e(defpackage.dff r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r19.e(dff, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        o19 o19Var = (o19) obj;
        if (o19Var.a) {
            if (view == o19Var.b) {
                return true;
            }
            return false;
        } else if (view == o19Var.c) {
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
        s19 s19Var = this.h;
        int size2 = s19Var.b1.size();
        if (s19Var.m1) {
            size2++;
        }
        qi7 qi7Var = s19Var.W0;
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
        s19 s19Var = this.h;
        int size = s19Var.b1.size();
        if (s19Var.m1) {
            size++;
        }
        if (size >= 2) {
            return s19Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
