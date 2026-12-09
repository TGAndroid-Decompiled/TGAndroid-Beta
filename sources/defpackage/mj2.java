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

    public final void a(ig9 ig9Var, boolean z) {
        RecyclerView.n(ig9Var);
        if (ig9Var.e(16384)) {
            ig9Var.p(0, 16384);
            aqc.l(ig9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            mf9 mf9Var = recyclerView.x;
            if (mf9Var != null) {
                mf9Var.A(ig9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.s(ig9Var);
            }
        }
        ig9Var.t = null;
        ag9 ag9Var = (ag9) this.g;
        if (ag9Var == null) {
            ag9Var = new ag9();
            this.g = ag9Var;
        }
        int i = ig9Var.f;
        ArrayList arrayList = ag9Var.b(i).a;
        if (((zf9) ag9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ig9Var.o();
        arrayList.add(ig9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        fg9 fg9Var = recyclerView.v0;
        if (i >= 0 && i < fg9Var.b()) {
            if (!fg9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = op9.m(i, "invalid position ", ". State item count is ");
        m.append(fg9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final mj2 c(a20 a20Var) {
        return new mj2((ur4) this.c, (ur4) this.d, this.a, this.b, a20Var, (s30) this.f, (o0c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ur4) this.c).t, "audio/raw");
    }

    public final void e(mf9 mf9Var, mf9 mf9Var2) {
        ((ArrayList) this.c).clear();
        f();
        ag9 ag9Var = (ag9) this.g;
        if (ag9Var == null) {
            ag9Var = new ag9();
            this.g = ag9Var;
        }
        if (mf9Var != null) {
            ag9Var.b--;
        }
        if (ag9Var.b == 0) {
            ag9Var.a();
        }
        if (mf9Var2 != null) {
            ag9Var.b++;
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
        a((ig9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ig9 V = RecyclerView.V(view);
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

    public final void i(defpackage.ig9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.i(ig9):void");
    }

    public final void j(View view) {
        rf9 rf9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ig9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (rf9Var = recyclerView.d0) != null && !rf9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            jh6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.ig9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.k(int, long):ig9");
    }

    public final void l(ig9 ig9Var) {
        if (ig9Var.q) {
            ((ArrayList) this.d).remove(ig9Var);
        } else {
            ((ArrayList) this.c).remove(ig9Var);
        }
        ig9Var.p = null;
        ig9Var.q = false;
        ig9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        tf9 tf9Var = ((RecyclerView) this.h).y;
        if (tf9Var != null) {
            i = tf9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public mj2(ur4 ur4Var, ur4 ur4Var2, int i, int i2, a20 a20Var, s30 s30Var, o0c o0cVar, Object obj) {
        this.c = ur4Var;
        this.d = ur4Var2;
        this.a = i;
        this.b = i2;
        this.e = a20Var;
        this.f = s30Var;
        this.g = o0cVar;
        this.h = obj;
    }

    public mj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
