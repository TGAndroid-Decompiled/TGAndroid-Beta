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

    public final void a(ue9 ue9Var, boolean z) {
        RecyclerView.n(ue9Var);
        if (ue9Var.e(16384)) {
            ue9Var.p(0, 16384);
            zoc.l(ue9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            yd9 yd9Var = recyclerView.x;
            if (yd9Var != null) {
                yd9Var.A(ue9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.w(ue9Var);
            }
        }
        ue9Var.t = null;
        me9 me9Var = (me9) this.g;
        if (me9Var == null) {
            me9Var = new me9();
            this.g = me9Var;
        }
        int i = ue9Var.f;
        ArrayList arrayList = me9Var.b(i).a;
        if (((le9) me9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ue9Var.o();
        arrayList.add(ue9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        re9 re9Var = recyclerView.v0;
        if (i >= 0 && i < re9Var.b()) {
            if (!re9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = io9.l(i, "invalid position ", ". State item count is ");
        l.append(re9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final dj2 c(q10 q10Var) {
        return new dj2((mr4) this.c, (mr4) this.d, this.a, this.b, q10Var, (i30) this.f, (nzb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((mr4) this.c).t, "audio/raw");
    }

    public final void e(yd9 yd9Var, yd9 yd9Var2) {
        ((ArrayList) this.c).clear();
        f();
        me9 me9Var = (me9) this.g;
        if (me9Var == null) {
            me9Var = new me9();
            this.g = me9Var;
        }
        if (yd9Var != null) {
            me9Var.b--;
        }
        if (me9Var.b == 0) {
            me9Var.a();
        }
        if (yd9Var2 != null) {
            me9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        co coVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = coVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        coVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ue9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ue9 V = RecyclerView.V(view);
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

    public final void i(defpackage.ue9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.i(ue9):void");
    }

    public final void j(View view) {
        de9 de9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ue9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (de9Var = recyclerView.d0) != null && !de9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            zf6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.ue9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.k(int, long):ue9");
    }

    public final void l(ue9 ue9Var) {
        if (ue9Var.q) {
            ((ArrayList) this.d).remove(ue9Var);
        } else {
            ((ArrayList) this.c).remove(ue9Var);
        }
        ue9Var.p = null;
        ue9Var.q = false;
        ue9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        fe9 fe9Var = ((RecyclerView) this.h).y;
        if (fe9Var != null) {
            i = fe9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public dj2(mr4 mr4Var, mr4 mr4Var2, int i, int i2, q10 q10Var, i30 i30Var, nzb nzbVar, Object obj) {
        this.c = mr4Var;
        this.d = mr4Var2;
        this.a = i;
        this.b = i2;
        this.e = q10Var;
        this.f = i30Var;
        this.g = nzbVar;
        this.h = obj;
    }

    public dj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
