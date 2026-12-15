package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class h9b extends vsc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final yxb e;
    public final long f;
    public gg9 g;
    public l45 h;
    public final ArrayList i = new ArrayList();

    public h9b(Context context, int i, boolean z, long j, int i2, yxb yxbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = yxbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        gg9 gg9Var = this.g;
        if (gg9Var != null) {
            gg9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        g9b g9bVar = new g9b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            g9bVar.setClipChildren(false);
            g9bVar.setClipToPadding(false);
            wjc wjcVar = g9bVar.a;
            wjcVar.setClipToPadding(false);
            wjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
            wjcVar.h3.r = false;
            wjcVar.setCaptureSectionsDecoratorAllowed(true);
            wjcVar.setOverScrollMode(0);
            l45 l45Var = this.h;
            if (l45Var != null) {
                l45Var.b(wjcVar);
            }
        }
        return g9bVar;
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
                return hi6.M0(2131744478, null);
            }
            return hi6.M0(2131744479, null);
        }
        return hi6.M0(2131744480, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((gic) arrayList.get(i)).A;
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
            d7b v = d7b.v(i2, this.c);
            arrayList.add(gic.F(0));
            if (v.K(1)) {
                arrayList.add(gic.F(1));
            }
            if (v.K(2)) {
                arrayList.add(gic.F(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i2);
        arrayList.add(gic.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(gic.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(gic.F(2));
        }
    }
}
