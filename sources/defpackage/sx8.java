package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class sx8 extends ij2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public ne0 g;
    public final tx8 h;

    public sx8(tx8 tx8Var, Context context, xu8 xu8Var) {
        this.h = tx8Var;
        this.e = context;
        this.g = xu8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(enc encVar, Object obj) {
        qx8 qx8Var = (qx8) obj;
        View view = qx8Var.b;
        if (view != null) {
            encVar.removeView(view);
        }
        if (qx8Var.a) {
            return;
        }
        ox8 ox8Var = qx8Var.c;
        if (ox8Var.getImageReceiver().n0 != null) {
            Drawable t = ox8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(ox8Var);
            }
        }
        ox8Var.setRoundRadius(0);
        encVar.removeView(ox8Var);
        ox8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((qx8) obj);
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
    public final java.lang.Object e(defpackage.enc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx8.e(enc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        qx8 qx8Var = (qx8) obj;
        if (qx8Var.a) {
            if (view == qx8Var.b) {
                return true;
            }
            return false;
        } else if (view == qx8Var.c) {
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
                ((ne0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        tx8 tx8Var = this.h;
        int size2 = tx8Var.Y0.size();
        if (tx8Var.j1) {
            size2++;
        }
        of7 of7Var = tx8Var.T0;
        if (of7Var == null) {
            size = 0;
        } else {
            size = of7Var.b.size();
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
        tx8 tx8Var = this.h;
        int size = tx8Var.Y0.size();
        if (tx8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return tx8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
