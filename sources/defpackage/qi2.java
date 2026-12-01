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

    public final void a(vc9 vc9Var, boolean z) {
        RecyclerView.n(vc9Var);
        if (vc9Var.e(16384)) {
            vc9Var.p(0, 16384);
            imc.l(vc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            yb9 yb9Var = recyclerView.x;
            if (yb9Var != null) {
                yb9Var.A(vc9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(vc9Var);
            }
        }
        vc9Var.t = null;
        nc9 nc9Var = (nc9) this.g;
        if (nc9Var == null) {
            nc9Var = new nc9();
            this.g = nc9Var;
        }
        int i = vc9Var.f;
        ArrayList arrayList = nc9Var.b(i).a;
        if (((mc9) nc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        vc9Var.o();
        arrayList.add(vc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        sc9 sc9Var = recyclerView.v0;
        if (i >= 0 && i < sc9Var.b()) {
            if (!sc9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = jm9.l(i, "invalid position ", ". State item count is ");
        l.append(sc9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final qi2 c(c10 c10Var) {
        return new qi2((jq4) this.c, (jq4) this.d, this.a, this.b, c10Var, (u20) this.f, (zwb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((jq4) this.c).t, "audio/raw");
    }

    public final void e(yb9 yb9Var, yb9 yb9Var2) {
        ((ArrayList) this.c).clear();
        f();
        nc9 nc9Var = (nc9) this.g;
        if (nc9Var == null) {
            nc9Var = new nc9();
            this.g = nc9Var;
        }
        if (yb9Var != null) {
            nc9Var.b--;
        }
        if (nc9Var.b == 0) {
            nc9Var.a();
        }
        if (yb9Var2 != null) {
            nc9Var.b++;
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
        a((vc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vc9 V = RecyclerView.V(view);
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

    public final void i(defpackage.vc9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi2.i(vc9):void");
    }

    public final void j(View view) {
        dc9 dc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        vc9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (dc9Var = recyclerView.d0) != null && !dc9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            te6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.vc9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi2.k(int, long):vc9");
    }

    public final void l(vc9 vc9Var) {
        if (vc9Var.q) {
            ((ArrayList) this.d).remove(vc9Var);
        } else {
            ((ArrayList) this.c).remove(vc9Var);
        }
        vc9Var.p = null;
        vc9Var.q = false;
        vc9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        gc9 gc9Var = ((RecyclerView) this.h).y;
        if (gc9Var != null) {
            i = gc9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public qi2(jq4 jq4Var, jq4 jq4Var2, int i, int i2, c10 c10Var, u20 u20Var, zwb zwbVar, Object obj) {
        this.c = jq4Var;
        this.d = jq4Var2;
        this.a = i;
        this.b = i2;
        this.e = c10Var;
        this.f = u20Var;
        this.g = zwbVar;
        this.h = obj;
    }

    public qi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
