package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class dj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public dj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(od9 od9Var, boolean z) {
        RecyclerView.n(od9Var);
        if (od9Var.e(16384)) {
            od9Var.p(0, 16384);
            jnc.l(od9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            rc9 rc9Var = recyclerView.x;
            if (rc9Var != null) {
                rc9Var.A(od9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(od9Var);
            }
        }
        od9Var.t = null;
        gd9 gd9Var = (gd9) this.g;
        if (gd9Var == null) {
            gd9Var = new gd9();
            this.g = gd9Var;
        }
        int i = od9Var.f;
        ArrayList arrayList = gd9Var.b(i).a;
        if (((fd9) gd9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        od9Var.o();
        arrayList.add(od9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ld9 ld9Var = recyclerView.v0;
        if (i >= 0 && i < ld9Var.b()) {
            if (!ld9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = cn9.m(i, "invalid position ", ". State item count is ");
        m.append(ld9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final dj2 c(p10 p10Var) {
        return new dj2((cr4) this.c, (cr4) this.d, this.a, this.b, p10Var, (h30) this.f, (wxb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((cr4) this.c).t, "audio/raw");
    }

    public final void e(rc9 rc9Var, rc9 rc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        gd9 gd9Var = (gd9) this.g;
        if (gd9Var == null) {
            gd9Var = new gd9();
            this.g = gd9Var;
        }
        if (rc9Var != null) {
            gd9Var.b--;
        }
        if (gd9Var.b == 0) {
            gd9Var.a();
        }
        if (rc9Var2 != null) {
            gd9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        bo boVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = boVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        boVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((od9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        od9 V = RecyclerView.V(view);
        if (V.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (V.k()) {
            V.p.l(V);
        } else if (V.s()) {
            V.l &= -33;
        }
        i(V);
        if (recyclerView.d0 != null && !V.i()) {
            recyclerView.d0.f(V);
        }
    }

    public final void i(defpackage.od9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.i(od9):void");
    }

    public final void j(View view) {
        wc9 wc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        od9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (wc9Var = recyclerView.d0) != null && !wc9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            nf6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.od9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.k(int, long):od9");
    }

    public final void l(od9 od9Var) {
        if (od9Var.q) {
            ((ArrayList) this.d).remove(od9Var);
        } else {
            ((ArrayList) this.c).remove(od9Var);
        }
        od9Var.p = null;
        od9Var.q = false;
        od9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        zc9 zc9Var = ((RecyclerView) this.h).y;
        if (zc9Var != null) {
            i = zc9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public dj2(cr4 cr4Var, cr4 cr4Var2, int i, int i2, p10 p10Var, h30 h30Var, wxb wxbVar, Object obj) {
        this.c = cr4Var;
        this.d = cr4Var2;
        this.a = i;
        this.b = i2;
        this.e = p10Var;
        this.f = h30Var;
        this.g = wxbVar;
        this.h = obj;
    }

    public dj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
