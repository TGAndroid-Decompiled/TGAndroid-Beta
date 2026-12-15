package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class e9b extends nsc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final rxb e;
    public final long f;
    public dg9 g;
    public j45 h;
    public final ArrayList i = new ArrayList();

    public e9b(Context context, int i, boolean z, long j, int i2, rxb rxbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = rxbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        dg9 dg9Var = this.g;
        if (dg9Var != null) {
            dg9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        d9b d9bVar = new d9b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            d9bVar.setClipChildren(false);
            d9bVar.setClipToPadding(false);
            pjc pjcVar = d9bVar.a;
            pjcVar.setClipToPadding(false);
            pjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
            pjcVar.h3.r = false;
            pjcVar.setCaptureSectionsDecoratorAllowed(true);
            pjcVar.setOverScrollMode(0);
            j45 j45Var = this.h;
            if (j45Var != null) {
                j45Var.b(pjcVar);
            }
        }
        return d9bVar;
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
                return fi6.M0(2131744478, null);
            }
            return fi6.M0(2131744479, null);
        }
        return fi6.M0(2131744480, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((zhc) arrayList.get(i)).A;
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
            a7b v = a7b.v(i2, this.c);
            arrayList.add(zhc.F(0));
            if (v.K(1)) {
                arrayList.add(zhc.F(1));
            }
            if (v.K(2)) {
                arrayList.add(zhc.F(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i2);
        arrayList.add(zhc.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(zhc.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(zhc.F(2));
        }
    }
}
