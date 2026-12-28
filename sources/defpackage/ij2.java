package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class ij2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public ij2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(kg9 kg9Var, boolean z) {
        RecyclerView.p(kg9Var);
        if (kg9Var.e(16384)) {
            kg9Var.p(0, 16384);
            fef.l(kg9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            of9 of9Var = recyclerView.x;
            if (of9Var != null) {
                of9Var.A(kg9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.L0(kg9Var);
            }
        }
        kg9Var.t = null;
        cg9 cg9Var = (cg9) this.g;
        if (cg9Var == null) {
            cg9Var = new cg9();
            this.g = cg9Var;
        }
        int i = kg9Var.f;
        ArrayList arrayList = cg9Var.b(i).a;
        if (((bg9) cg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        kg9Var.o();
        arrayList.add(kg9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        hg9 hg9Var = recyclerView.y0;
        if (i >= 0 && i < hg9Var.b()) {
            if (!hg9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = emb.m(i, "invalid position ", ". State item count is ");
        m.append(hg9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final ij2 c(t20 t20Var) {
        return new ij2((dt4) this.c, (dt4) this.d, this.a, this.b, t20Var, (l40) this.f, (cne) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((dt4) this.c).t, "audio/raw");
    }

    public final void e(of9 of9Var, of9 of9Var2) {
        ((ArrayList) this.c).clear();
        f();
        cg9 cg9Var = (cg9) this.g;
        if (cg9Var == null) {
            cg9Var = new cg9();
            this.g = cg9Var;
        }
        if (of9Var != null) {
            cg9Var.b--;
        }
        if (cg9Var.b == 0) {
            cg9Var.a();
        }
        if (of9Var2 != null) {
            cg9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        cp cpVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = cpVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        cpVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((kg9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        kg9 X = RecyclerView.X(view);
        if (X.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (X.k()) {
            X.p.l(X);
        } else if (X.s()) {
            X.l &= -33;
        }
        i(X);
        if (recyclerView.g0 != null && !X.i()) {
            recyclerView.g0.f(X);
        }
    }

    public final void i(defpackage.kg9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.i(kg9):void");
    }

    public final void j(View view) {
        tf9 tf9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        kg9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (tf9Var = recyclerView.g0) != null && !tf9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            ji6.l("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.kg9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.k(int, long):kg9");
    }

    public final void l(kg9 kg9Var) {
        if (kg9Var.q) {
            ((ArrayList) this.d).remove(kg9Var);
        } else {
            ((ArrayList) this.c).remove(kg9Var);
        }
        kg9Var.p = null;
        kg9Var.q = false;
        kg9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        vf9 vf9Var = ((RecyclerView) this.h).y;
        if (vf9Var != null) {
            i = vf9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ij2(dt4 dt4Var, dt4 dt4Var2, int i, int i2, t20 t20Var, l40 l40Var, cne cneVar, Object obj) {
        this.c = dt4Var;
        this.d = dt4Var2;
        this.a = i;
        this.b = i2;
        this.e = t20Var;
        this.f = l40Var;
        this.g = cneVar;
        this.h = obj;
    }

    public ij2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
