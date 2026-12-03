package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class ej2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ej2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(pd9 pd9Var, boolean z) {
        RecyclerView.n(pd9Var);
        if (pd9Var.e(16384)) {
            pd9Var.p(0, 16384);
            knc.l(pd9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            sc9 sc9Var = recyclerView.x;
            if (sc9Var != null) {
                sc9Var.A(pd9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(pd9Var);
            }
        }
        pd9Var.t = null;
        hd9 hd9Var = (hd9) this.g;
        if (hd9Var == null) {
            hd9Var = new hd9();
            this.g = hd9Var;
        }
        int i = pd9Var.f;
        ArrayList arrayList = hd9Var.b(i).a;
        if (((gd9) hd9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        pd9Var.o();
        arrayList.add(pd9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        md9 md9Var = recyclerView.v0;
        if (i >= 0 && i < md9Var.b()) {
            if (!md9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = ep9.l(i, "invalid position ", ". State item count is ");
        l.append(md9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final ej2 c(q10 q10Var) {
        return new ej2((er4) this.c, (er4) this.d, this.a, this.b, q10Var, (i30) this.f, (wxb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((er4) this.c).t, "audio/raw");
    }

    public final void e(sc9 sc9Var, sc9 sc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        hd9 hd9Var = (hd9) this.g;
        if (hd9Var == null) {
            hd9Var = new hd9();
            this.g = hd9Var;
        }
        if (sc9Var != null) {
            hd9Var.b--;
        }
        if (hd9Var.b == 0) {
            hd9Var.a();
        }
        if (sc9Var2 != null) {
            hd9Var.b++;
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
        a((pd9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        pd9 V = RecyclerView.V(view);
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

    public final void i(defpackage.pd9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej2.i(pd9):void");
    }

    public final void j(View view) {
        xc9 xc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pd9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (xc9Var = recyclerView.d0) != null && !xc9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            pf6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.pd9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej2.k(int, long):pd9");
    }

    public final void l(pd9 pd9Var) {
        if (pd9Var.q) {
            ((ArrayList) this.d).remove(pd9Var);
        } else {
            ((ArrayList) this.c).remove(pd9Var);
        }
        pd9Var.p = null;
        pd9Var.q = false;
        pd9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        ad9 ad9Var = ((RecyclerView) this.h).y;
        if (ad9Var != null) {
            i = ad9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ej2(er4 er4Var, er4 er4Var2, int i, int i2, q10 q10Var, i30 i30Var, wxb wxbVar, Object obj) {
        this.c = er4Var;
        this.d = er4Var2;
        this.a = i;
        this.b = i2;
        this.e = q10Var;
        this.f = i30Var;
        this.g = wxbVar;
        this.h = obj;
    }

    public ej2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
