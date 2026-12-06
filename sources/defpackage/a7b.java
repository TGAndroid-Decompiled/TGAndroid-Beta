package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class a7b extends kqc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final nvb e;
    public final long f;
    public fe9 g;
    public t25 h;
    public final ArrayList i = new ArrayList();

    public a7b(Context context, int i, boolean z, long j, int i2, nvb nvbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = nvbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        fe9 fe9Var = this.g;
        if (fe9Var != null) {
            fe9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        z6b z6bVar = new z6b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            z6bVar.setClipChildren(false);
            z6bVar.setClipToPadding(false);
            mhc mhcVar = z6bVar.a;
            mhcVar.setClipToPadding(false);
            mhcVar.z1(ul.M(12.0f), ul.M(16.0f), false);
            mhcVar.h3.r = false;
            mhcVar.setCaptureSectionsDecoratorAllowed(true);
            mhcVar.setOverScrollMode(0);
            t25 t25Var = this.h;
            if (t25Var != null) {
                t25Var.b(mhcVar);
            }
        }
        return z6bVar;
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
                return fg6.M0(2131744517, null);
            }
            return fg6.M0(2131744518, null);
        }
        return fg6.M0(2131744519, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((yfc) arrayList.get(i)).A;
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
            x4b v = x4b.v(i2, this.c);
            arrayList.add(yfc.E(0));
            if (v.K(1)) {
                arrayList.add(yfc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(yfc.E(2));
                return;
            }
            return;
        }
        ou0 g = ou0.g(i2);
        arrayList.add(yfc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(yfc.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(yfc.E(2));
        }
    }
}
