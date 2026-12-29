package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class j9b extends ijf {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final ule e;
    public final long f;
    public eh9 g;
    public d65 h;
    public final ArrayList i = new ArrayList();

    public j9b(Context context, int i, boolean z, long j, int i2, ule uleVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = uleVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        eh9 eh9Var = this.g;
        if (eh9Var != null) {
            eh9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        i9b i9bVar = new i9b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            i9bVar.setClipChildren(false);
            i9bVar.setClipToPadding(false);
            l8f l8fVar = i9bVar.a;
            l8fVar.setClipToPadding(false);
            l8fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
            l8fVar.j3.r = false;
            l8fVar.setCaptureSectionsDecoratorAllowed(true);
            l8fVar.setOverScrollMode(0);
            d65 d65Var = this.h;
            if (d65Var != null) {
                d65Var.b(l8fVar);
            }
        }
        return i9bVar;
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
                return fj6.M0(2131744338, null);
            }
            return fj6.M0(2131744339, null);
        }
        return fj6.M0(2131744340, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((v6f) arrayList.get(i)).A;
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
            h7b v = h7b.v(i2, this.c);
            arrayList.add(v6f.F(0));
            if (v.K(1)) {
                arrayList.add(v6f.F(1));
            }
            if (v.K(2)) {
                arrayList.add(v6f.F(2));
                return;
            }
            return;
        }
        bv0 g = bv0.g(i2);
        arrayList.add(v6f.F(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(v6f.F(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(v6f.F(2));
        }
    }
}
