package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class dbb extends gwc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final k0c e;
    public final long f;
    public ei9 g;
    public x45 h;
    public final ArrayList i = new ArrayList();

    public dbb(Context context, int i, boolean z, long j, int i2, k0c k0cVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = k0cVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        ei9 ei9Var = this.g;
        if (ei9Var != null) {
            ei9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        cbb cbbVar = new cbb(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            cbbVar.setClipChildren(false);
            cbbVar.setClipToPadding(false);
            pmc pmcVar = cbbVar.a;
            pmcVar.setClipToPadding(false);
            pmcVar.A1(bm.M(12.0f), bm.M(16.0f), false);
            pmcVar.g3.r = false;
            pmcVar.setCaptureSectionsDecoratorAllowed(true);
            pmcVar.setOverScrollMode(0);
            x45 x45Var = this.h;
            if (x45Var != null) {
                x45Var.b(pmcVar);
            }
        }
        return cbbVar;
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
                return wi6.M0(2131744399, null);
            }
            return wi6.M0(2131744400, null);
        }
        return wi6.M0(2131744401, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((ykc) arrayList.get(i)).A;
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
            a9b v = a9b.v(i2, this.c);
            arrayList.add(ykc.F(0));
            if (v.K(1)) {
                arrayList.add(ykc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(ykc.F(2));
                return;
            }
            return;
        }
        pu0 g = pu0.g(i2);
        arrayList.add(ykc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(ykc.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(ykc.F(2));
        }
    }
}
