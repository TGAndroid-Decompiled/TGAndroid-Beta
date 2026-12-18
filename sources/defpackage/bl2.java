package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class bl2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public bl2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(co9 co9Var, boolean z) {
        RecyclerView.p(co9Var);
        if (co9Var.e(16384)) {
            co9Var.p(0, 16384);
            c2d.l(co9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            gn9 gn9Var = recyclerView.x;
            if (gn9Var != null) {
                gn9Var.A(co9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.I(co9Var);
            }
        }
        co9Var.t = null;
        un9 un9Var = (un9) this.g;
        if (un9Var == null) {
            un9Var = new un9();
            this.g = un9Var;
        }
        int i = co9Var.f;
        ArrayList arrayList = un9Var.b(i).a;
        if (((tn9) un9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        co9Var.o();
        arrayList.add(co9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zn9 zn9Var = recyclerView.y0;
        if (i >= 0 && i < zn9Var.b()) {
            if (!zn9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = le9.m(i, "invalid position ", ". State item count is ");
        m.append(zn9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final bl2 c(j20 j20Var) {
        return new bl2((ew4) this.c, (ew4) this.d, this.a, this.b, j20Var, (b40) this.f, (uac) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ew4) this.c).t, "audio/raw");
    }

    public final void e(gn9 gn9Var, gn9 gn9Var2) {
        ((ArrayList) this.c).clear();
        f();
        un9 un9Var = (un9) this.g;
        if (un9Var == null) {
            un9Var = new un9();
            this.g = un9Var;
        }
        if (gn9Var != null) {
            un9Var.b--;
        }
        if (un9Var.b == 0) {
            un9Var.a();
        }
        if (gn9Var2 != null) {
            un9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        ro roVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = roVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        roVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((co9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        co9 X = RecyclerView.X(view);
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

    public final void i(defpackage.co9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl2.i(co9):void");
    }

    public final void j(View view) {
        ln9 ln9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        co9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (ln9Var = recyclerView.g0) != null && !ln9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            nn6.k("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.co9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl2.k(int, long):co9");
    }

    public final void l(co9 co9Var) {
        if (co9Var.q) {
            ((ArrayList) this.d).remove(co9Var);
        } else {
            ((ArrayList) this.c).remove(co9Var);
        }
        co9Var.p = null;
        co9Var.q = false;
        co9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        nn9 nn9Var = ((RecyclerView) this.h).y;
        if (nn9Var != null) {
            i = nn9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public bl2(ew4 ew4Var, ew4 ew4Var2, int i, int i2, j20 j20Var, b40 b40Var, uac uacVar, Object obj) {
        this.c = ew4Var;
        this.d = ew4Var2;
        this.a = i;
        this.b = i2;
        this.e = j20Var;
        this.f = b40Var;
        this.g = uacVar;
        this.h = obj;
    }

    public bl2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
