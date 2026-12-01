package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class qi2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public qi2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(zc9 zc9Var, boolean z) {
        RecyclerView.n(zc9Var);
        if (zc9Var.e(16384)) {
            zc9Var.p(0, 16384);
            pmc.l(zc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            cc9 cc9Var = recyclerView.x;
            if (cc9Var != null) {
                cc9Var.A(zc9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(zc9Var);
            }
        }
        zc9Var.t = null;
        rc9 rc9Var = (rc9) this.g;
        if (rc9Var == null) {
            rc9Var = new rc9();
            this.g = rc9Var;
        }
        int i = zc9Var.f;
        ArrayList arrayList = rc9Var.b(i).a;
        if (((qc9) rc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        zc9Var.o();
        arrayList.add(zc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        wc9 wc9Var = recyclerView.v0;
        if (i >= 0 && i < wc9Var.b()) {
            if (!wc9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = nm9.l(i, "invalid position ", ". State item count is ");
        l.append(wc9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final qi2 c(c10 c10Var) {
        return new qi2((jq4) this.c, (jq4) this.d, this.a, this.b, c10Var, (u20) this.f, (exb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((jq4) this.c).t, "audio/raw");
    }

    public final void e(cc9 cc9Var, cc9 cc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        rc9 rc9Var = (rc9) this.g;
        if (rc9Var == null) {
            rc9Var = new rc9();
            this.g = rc9Var;
        }
        if (cc9Var != null) {
            rc9Var.b--;
        }
        if (rc9Var.b == 0) {
            rc9Var.a();
        }
        if (cc9Var2 != null) {
            rc9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        on onVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = onVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        onVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((zc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zc9 V = RecyclerView.V(view);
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

    public final void i(defpackage.zc9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi2.i(zc9):void");
    }

    public final void j(View view) {
        hc9 hc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zc9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (hc9Var = recyclerView.d0) != null && !hc9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            te6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.zc9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi2.k(int, long):zc9");
    }

    public final void l(zc9 zc9Var) {
        if (zc9Var.q) {
            ((ArrayList) this.d).remove(zc9Var);
        } else {
            ((ArrayList) this.c).remove(zc9Var);
        }
        zc9Var.p = null;
        zc9Var.q = false;
        zc9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        kc9 kc9Var = ((RecyclerView) this.h).y;
        if (kc9Var != null) {
            i = kc9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public qi2(jq4 jq4Var, jq4 jq4Var2, int i, int i2, c10 c10Var, u20 u20Var, exb exbVar, Object obj) {
        this.c = jq4Var;
        this.d = jq4Var2;
        this.a = i;
        this.b = i2;
        this.e = c10Var;
        this.f = u20Var;
        this.g = exbVar;
        this.h = obj;
    }

    public qi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
