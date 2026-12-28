package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class q7b extends lff {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final wie e;
    public final long f;
    public mf9 g;
    public c65 h;
    public final ArrayList i = new ArrayList();

    public q7b(Context context, int i, boolean z, long j, int i2, wie wieVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = wieVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        mf9 mf9Var = this.g;
        if (mf9Var != null) {
            mf9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        p7b p7bVar = new p7b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            p7bVar.setClipChildren(false);
            p7bVar.setClipToPadding(false);
            t4f t4fVar = p7bVar.a;
            t4fVar.setClipToPadding(false);
            t4fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
            t4fVar.j3.r = false;
            t4fVar.setCaptureSectionsDecoratorAllowed(true);
            t4fVar.setOverScrollMode(0);
            c65 c65Var = this.h;
            if (c65Var != null) {
                c65Var.b(t4fVar);
            }
        }
        return p7bVar;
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
                return ki6.M0(2131744371, null);
            }
            return ki6.M0(2131744372, null);
        }
        return ki6.M0(2131744373, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((d3f) arrayList.get(i)).A;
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
            o5b v = o5b.v(i2, this.c);
            arrayList.add(d3f.F(0));
            if (v.K(1)) {
                arrayList.add(d3f.F(1));
            }
            if (v.K(2)) {
                arrayList.add(d3f.F(2));
                return;
            }
            return;
        }
        bv0 g = bv0.g(i2);
        arrayList.add(d3f.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(d3f.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(d3f.F(2));
        }
    }
}
