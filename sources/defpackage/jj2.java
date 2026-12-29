package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class jj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public jj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(ci9 ci9Var, boolean z) {
        RecyclerView.p(ci9Var);
        if (ci9Var.e(16384)) {
            ci9Var.p(0, 16384);
            cif.l(ci9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            gh9 gh9Var = recyclerView.x;
            if (gh9Var != null) {
                gh9Var.A(ci9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.L0(ci9Var);
            }
        }
        ci9Var.t = null;
        uh9 uh9Var = (uh9) this.g;
        if (uh9Var == null) {
            uh9Var = new uh9();
            this.g = uh9Var;
        }
        int i = ci9Var.f;
        ArrayList arrayList = uh9Var.b(i).a;
        if (((th9) uh9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ci9Var.o();
        arrayList.add(ci9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zh9 zh9Var = recyclerView.y0;
        if (i >= 0 && i < zh9Var.b()) {
            if (!zh9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = mob.m(i, "invalid position ", ". State item count is ");
        m.append(zh9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final jj2 c(t20 t20Var) {
        return new jj2((et4) this.c, (et4) this.d, this.a, this.b, t20Var, (l40) this.f, (dqe) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((et4) this.c).t, "audio/raw");
    }

    public final void e(gh9 gh9Var, gh9 gh9Var2) {
        ((ArrayList) this.c).clear();
        f();
        uh9 uh9Var = (uh9) this.g;
        if (uh9Var == null) {
            uh9Var = new uh9();
            this.g = uh9Var;
        }
        if (gh9Var != null) {
            uh9Var.b--;
        }
        if (uh9Var.b == 0) {
            uh9Var.a();
        }
        if (gh9Var2 != null) {
            uh9Var.b++;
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
        a((ci9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ci9 X = RecyclerView.X(view);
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

    public final void i(defpackage.ci9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj2.i(ci9):void");
    }

    public final void j(View view) {
        lh9 lh9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ci9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (lh9Var = recyclerView.g0) != null && !lh9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            ej6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.ci9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj2.k(int, long):ci9");
    }

    public final void l(ci9 ci9Var) {
        if (ci9Var.q) {
            ((ArrayList) this.d).remove(ci9Var);
        } else {
            ((ArrayList) this.c).remove(ci9Var);
        }
        ci9Var.p = null;
        ci9Var.q = false;
        ci9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        nh9 nh9Var = ((RecyclerView) this.h).y;
        if (nh9Var != null) {
            i = nh9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public jj2(et4 et4Var, et4 et4Var2, int i, int i2, t20 t20Var, l40 l40Var, dqe dqeVar, Object obj) {
        this.c = et4Var;
        this.d = et4Var2;
        this.a = i;
        this.b = i2;
        this.e = t20Var;
        this.f = l40Var;
        this.g = dqeVar;
        this.h = obj;
    }

    public jj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
