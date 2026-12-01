package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class j4b extends pnc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final ysb e;
    public final long f;
    public yb9 g;
    public k15 h;
    public final ArrayList i = new ArrayList();

    public j4b(Context context, int i, boolean z, long j, int i2, ysb ysbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = ysbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        yb9 yb9Var = this.g;
        if (yb9Var != null) {
            yb9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        i4b i4bVar = new i4b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            i4bVar.setClipChildren(false);
            i4bVar.setClipToPadding(false);
            tec tecVar = i4bVar.a;
            tecVar.setClipToPadding(false);
            tecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
            tecVar.g3.r = false;
            tecVar.setCaptureSectionsDecoratorAllowed(true);
            tecVar.setOverScrollMode(0);
            k15 k15Var = this.h;
            if (k15Var != null) {
                k15Var.b(tecVar);
            }
        }
        return i4bVar;
    }

    @Override
    public final int e() {
        return this.i.size();
    }

    @Override
    public final CharSequence g(int i) {
        int h = h(i);
        if (h != 0) {
            if (h != 1) {
                if (h != 2) {
                    return "";
                }
                return ve6.M0(2131744567, null);
            }
            return ve6.M0(2131744568, null);
        }
        return ve6.M0(2131744569, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((fdc) arrayList.get(i)).A;
            }
            return 0;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i == 0) {
            i2b v = i2b.v(i2, this.c);
            arrayList.add(fdc.E(0));
            if (v.K(1)) {
                arrayList.add(fdc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(fdc.E(2));
                return;
            }
            return;
        }
        wt0 g = wt0.g(i2);
        arrayList.add(fdc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(fdc.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(fdc.E(2));
        }
    }
}
