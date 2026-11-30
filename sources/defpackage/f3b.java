package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class f3b extends mmc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final trb e;
    public final long f;
    public va9 g;
    public n05 h;
    public final ArrayList i = new ArrayList();

    public f3b(Context context, int i, boolean z, long j, int i2, trb trbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = trbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        va9 va9Var = this.g;
        if (va9Var != null) {
            va9Var.M(view);
        }
    }

    @Override
    public final View d(int i) {
        e3b e3bVar = new e3b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            e3bVar.setClipChildren(false);
            e3bVar.setClipToPadding(false);
            odc odcVar = e3bVar.a;
            odcVar.setClipToPadding(false);
            odcVar.v1(hl.M(12.0f), hl.M(16.0f), false);
            odcVar.g3.r = false;
            odcVar.setCaptureSectionsDecoratorAllowed(true);
            odcVar.setOverScrollMode(0);
            n05 n05Var = this.h;
            if (n05Var != null) {
                n05Var.b(odcVar);
            }
        }
        return e3bVar;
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
                return xd6.M0(2131744567, null);
            }
            return xd6.M0(2131744568, null);
        }
        return xd6.M0(2131744569, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((acc) arrayList.get(i)).A;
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
            e1b v = e1b.v(i2, this.c);
            arrayList.add(acc.D(0));
            if (v.K(1)) {
                arrayList.add(acc.D(1));
            }
            if (v.K(2)) {
                arrayList.add(acc.D(2));
                return;
            }
            return;
        }
        kt0 g = kt0.g(i2);
        arrayList.add(acc.D(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(acc.D(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(acc.D(2));
        }
    }
}
