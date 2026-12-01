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

    public final void a(yc9 yc9Var, boolean z) {
        RecyclerView.n(yc9Var);
        if (yc9Var.e(16384)) {
            yc9Var.p(0, 16384);
            lmc.l(yc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            bc9 bc9Var = recyclerView.x;
            if (bc9Var != null) {
                bc9Var.A(yc9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(yc9Var);
            }
        }
        yc9Var.t = null;
        qc9 qc9Var = (qc9) this.g;
        if (qc9Var == null) {
            qc9Var = new qc9();
            this.g = qc9Var;
        }
        int i = yc9Var.f;
        ArrayList arrayList = qc9Var.b(i).a;
        if (((pc9) qc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        yc9Var.o();
        arrayList.add(yc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vc9 vc9Var = recyclerView.v0;
        if (i >= 0 && i < vc9Var.b()) {
            if (!vc9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = mm9.l(i, "invalid position ", ". State item count is ");
        l.append(vc9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final qi2 c(c10 c10Var) {
        return new qi2((kq4) this.c, (kq4) this.d, this.a, this.b, c10Var, (u20) this.f, (cxb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((kq4) this.c).t, "audio/raw");
    }

    public final void e(bc9 bc9Var, bc9 bc9Var2) {
        ((ArrayList) this.c).clear();
        f();
        qc9 qc9Var = (qc9) this.g;
        if (qc9Var == null) {
            qc9Var = new qc9();
            this.g = qc9Var;
        }
        if (bc9Var != null) {
            qc9Var.b--;
        }
        if (qc9Var.b == 0) {
            qc9Var.a();
        }
        if (bc9Var2 != null) {
            qc9Var.b++;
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
        a((yc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        yc9 V = RecyclerView.V(view);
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

    public final void i(defpackage.yc9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi2.i(yc9):void");
    }

    public final void j(View view) {
        gc9 gc9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        yc9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (gc9Var = recyclerView.d0) != null && !gc9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            ue6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.yc9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi2.k(int, long):yc9");
    }

    public final void l(yc9 yc9Var) {
        if (yc9Var.q) {
            ((ArrayList) this.d).remove(yc9Var);
        } else {
            ((ArrayList) this.c).remove(yc9Var);
        }
        yc9Var.p = null;
        yc9Var.q = false;
        yc9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        jc9 jc9Var = ((RecyclerView) this.h).y;
        if (jc9Var != null) {
            i = jc9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public qi2(kq4 kq4Var, kq4 kq4Var2, int i, int i2, c10 c10Var, u20 u20Var, cxb cxbVar, Object obj) {
        this.c = kq4Var;
        this.d = kq4Var2;
        this.a = i;
        this.b = i2;
        this.e = c10Var;
        this.f = u20Var;
        this.g = cxbVar;
        this.h = obj;
    }

    public qi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
