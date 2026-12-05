package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class r6b extends dqc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final hvb e;
    public final long f;
    public wd9 g;
    public n25 h;
    public final ArrayList i = new ArrayList();

    public r6b(Context context, int i, boolean z, long j, int i2, hvb hvbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = hvbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        wd9 wd9Var = this.g;
        if (wd9Var != null) {
            wd9Var.K(view);
        }
    }

    @Override
    public final View d(int i) {
        q6b q6bVar = new q6b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            q6bVar.setClipChildren(false);
            q6bVar.setClipToPadding(false);
            fhc fhcVar = q6bVar.a;
            fhcVar.setClipToPadding(false);
            fhcVar.y1(pl.M(12.0f), pl.M(16.0f), false);
            fhcVar.g3.r = false;
            fhcVar.setCaptureSectionsDecoratorAllowed(true);
            fhcVar.setOverScrollMode(0);
            n25 n25Var = this.h;
            if (n25Var != null) {
                n25Var.b(fhcVar);
            }
        }
        return q6bVar;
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
                return ag6.M0(2131744516, null);
            }
            return ag6.M0(2131744517, null);
        }
        return ag6.M0(2131744518, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((rfc) arrayList.get(i)).A;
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
            o4b v = o4b.v(i2, this.c);
            arrayList.add(rfc.E(0));
            if (v.K(1)) {
                arrayList.add(rfc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(rfc.E(2));
                return;
            }
            return;
        }
        ju0 g = ju0.g(i2);
        arrayList.add(rfc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(rfc.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(rfc.E(2));
        }
    }
}
