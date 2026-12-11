package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class mj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public mj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(zf9 zf9Var, boolean z) {
        RecyclerView.n(zf9Var);
        if (zf9Var.e(16384)) {
            zf9Var.p(0, 16384);
            qpc.l(zf9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            df9 df9Var = recyclerView.x;
            if (df9Var != null) {
                df9Var.A(zf9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(zf9Var);
            }
        }
        zf9Var.t = null;
        rf9 rf9Var = (rf9) this.g;
        if (rf9Var == null) {
            rf9Var = new rf9();
            this.g = rf9Var;
        }
        int i = zf9Var.f;
        ArrayList arrayList = rf9Var.b(i).a;
        if (((qf9) rf9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        zf9Var.o();
        arrayList.add(zf9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        wf9 wf9Var = recyclerView.v0;
        if (i >= 0 && i < wf9Var.b()) {
            if (!wf9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = gp9.m(i, "invalid position ", ". State item count is ");
        m.append(wf9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final mj2 c(z10 z10Var) {
        return new mj2((sr4) this.c, (sr4) this.d, this.a, this.b, z10Var, (r30) this.f, (j0c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((sr4) this.c).t, "audio/raw");
    }

    public final void e(df9 df9Var, df9 df9Var2) {
        ((ArrayList) this.c).clear();
        f();
        rf9 rf9Var = (rf9) this.g;
        if (rf9Var == null) {
            rf9Var = new rf9();
            this.g = rf9Var;
        }
        if (df9Var != null) {
            rf9Var.b--;
        }
        if (rf9Var.b == 0) {
            rf9Var.a();
        }
        if (df9Var2 != null) {
            rf9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        po poVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = poVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        poVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((zf9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zf9 V = RecyclerView.V(view);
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

    public final void i(defpackage.zf9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.i(zf9):void");
    }

    public final void j(View view) {
        if9 if9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        zf9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (if9Var = recyclerView.d0) != null && !if9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            ih6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.zf9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.k(int, long):zf9");
    }

    public final void l(zf9 zf9Var) {
        if (zf9Var.q) {
            ((ArrayList) this.d).remove(zf9Var);
        } else {
            ((ArrayList) this.c).remove(zf9Var);
        }
        zf9Var.p = null;
        zf9Var.q = false;
        zf9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        kf9 kf9Var = ((RecyclerView) this.h).y;
        if (kf9Var != null) {
            i = kf9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public mj2(sr4 sr4Var, sr4 sr4Var2, int i, int i2, z10 z10Var, r30 r30Var, j0c j0cVar, Object obj) {
        this.c = sr4Var;
        this.d = sr4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = j0cVar;
        this.h = obj;
    }

    public mj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
