package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class cm2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public cm2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(vo9 vo9Var, boolean z) {
        RecyclerView.p(vo9Var);
        if (vo9Var.e(16384)) {
            vo9Var.p(0, 16384);
            b3d.l(vo9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            zn9 zn9Var = recyclerView.x;
            if (zn9Var != null) {
                zn9Var.A(vo9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.C(vo9Var);
            }
        }
        vo9Var.t = null;
        no9 no9Var = (no9) this.g;
        if (no9Var == null) {
            no9Var = new no9();
            this.g = no9Var;
        }
        int i = vo9Var.f;
        ArrayList arrayList = no9Var.b(i).a;
        if (((mo9) no9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        vo9Var.o();
        arrayList.add(vo9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        so9 so9Var = recyclerView.y0;
        if (i >= 0 && i < so9Var.b()) {
            if (!so9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = bxb.l(i, "invalid position ", ". State item count is ");
        l.append(so9Var.b());
        l.append(recyclerView.F());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final cm2 c(k30 k30Var) {
        return new cm2((gx4) this.c, (gx4) this.d, this.a, this.b, k30Var, (c50) this.f, (lbc) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((gx4) this.c).t, "audio/raw");
    }

    public final void e(zn9 zn9Var, zn9 zn9Var2) {
        ((ArrayList) this.c).clear();
        f();
        no9 no9Var = (no9) this.g;
        if (no9Var == null) {
            no9Var = new no9();
            this.g = no9Var;
        }
        if (zn9Var != null) {
            no9Var.b--;
        }
        if (no9Var.b == 0) {
            no9Var.a();
        }
        if (zn9Var2 != null) {
            no9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        rp rpVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = rpVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        rpVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((vo9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vo9 X = RecyclerView.X(view);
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

    public final void i(defpackage.vo9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm2.i(vo9):void");
    }

    public final void j(View view) {
        eo9 eo9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        vo9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (eo9Var = recyclerView.g0) != null && !eo9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            to6.k("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.vo9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm2.k(int, long):vo9");
    }

    public final void l(vo9 vo9Var) {
        if (vo9Var.q) {
            ((ArrayList) this.d).remove(vo9Var);
        } else {
            ((ArrayList) this.c).remove(vo9Var);
        }
        vo9Var.p = null;
        vo9Var.q = false;
        vo9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        go9 go9Var = ((RecyclerView) this.h).y;
        if (go9Var != null) {
            i = go9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public cm2(gx4 gx4Var, gx4 gx4Var2, int i, int i2, k30 k30Var, c50 c50Var, lbc lbcVar, Object obj) {
        this.c = gx4Var;
        this.d = gx4Var2;
        this.a = i;
        this.b = i2;
        this.e = k30Var;
        this.f = c50Var;
        this.g = lbcVar;
        this.h = obj;
    }

    public cm2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
