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

    public final void a(ef9 ef9Var, boolean z) {
        RecyclerView.n(ef9Var);
        if (ef9Var.e(16384)) {
            ef9Var.p(0, 16384);
            gpc.l(ef9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            ie9 ie9Var = recyclerView.x;
            if (ie9Var != null) {
                ie9Var.A(ef9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(ef9Var);
            }
        }
        ef9Var.t = null;
        we9 we9Var = (we9) this.g;
        if (we9Var == null) {
            we9Var = new we9();
            this.g = we9Var;
        }
        int i = ef9Var.f;
        ArrayList arrayList = we9Var.b(i).a;
        if (((ve9) we9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ef9Var.o();
        arrayList.add(ef9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        bf9 bf9Var = recyclerView.v0;
        if (i >= 0 && i < bf9Var.b()) {
            if (!bf9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = to9.m(i, "invalid position ", ". State item count is ");
        m.append(bf9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final ij2 c(v10 v10Var) {
        return new ij2((or4) this.c, (or4) this.d, this.a, this.b, v10Var, (n30) this.f, (uzb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((or4) this.c).t, "audio/raw");
    }

    public final void e(ie9 ie9Var, ie9 ie9Var2) {
        ((ArrayList) this.c).clear();
        f();
        we9 we9Var = (we9) this.g;
        if (we9Var == null) {
            we9Var = new we9();
            this.g = we9Var;
        }
        if (ie9Var != null) {
            we9Var.b--;
        }
        if (we9Var.b == 0) {
            we9Var.a();
        }
        if (ie9Var2 != null) {
            we9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        io ioVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = ioVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        ioVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ef9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ef9 V = RecyclerView.V(view);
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

    public final void i(defpackage.ef9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.i(ef9):void");
    }

    public final void j(View view) {
        ne9 ne9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ef9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (ne9Var = recyclerView.d0) != null && !ne9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            eg6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.ef9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.k(int, long):ef9");
    }

    public final void l(ef9 ef9Var) {
        if (ef9Var.q) {
            ((ArrayList) this.d).remove(ef9Var);
        } else {
            ((ArrayList) this.c).remove(ef9Var);
        }
        ef9Var.p = null;
        ef9Var.q = false;
        ef9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        pe9 pe9Var = ((RecyclerView) this.h).y;
        if (pe9Var != null) {
            i = pe9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public ij2(or4 or4Var, or4 or4Var2, int i, int i2, v10 v10Var, n30 n30Var, uzb uzbVar, Object obj) {
        this.c = or4Var;
        this.d = or4Var2;
        this.a = i;
        this.b = i2;
        this.e = v10Var;
        this.f = n30Var;
        this.g = uzbVar;
        this.h = obj;
    }

    public ij2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
