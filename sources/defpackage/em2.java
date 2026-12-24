package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class em2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public em2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(vp9 vp9Var, boolean z) {
        RecyclerView.p(vp9Var);
        if (vp9Var.e(16384)) {
            vp9Var.p(0, 16384);
            m4d.l(vp9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            zo9 zo9Var = recyclerView.x;
            if (zo9Var != null) {
                zo9Var.A(vp9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.C(vp9Var);
            }
        }
        vp9Var.t = null;
        np9 np9Var = (np9) this.g;
        if (np9Var == null) {
            np9Var = new np9();
            this.g = np9Var;
        }
        int i = vp9Var.f;
        ArrayList arrayList = np9Var.b(i).a;
        if (((mp9) np9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        vp9Var.o();
        arrayList.add(vp9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        sp9 sp9Var = recyclerView.y0;
        if (i >= 0 && i < sp9Var.b()) {
            if (!sp9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder k = xyb.k(i, "invalid position ", ". State item count is ");
        k.append(sp9Var.b());
        k.append(recyclerView.F());
        throw new IndexOutOfBoundsException(k.toString());
    }

    public final em2 c(k30 k30Var) {
        return new em2((ix4) this.c, (ix4) this.d, this.a, this.b, k30Var, (c50) this.f, (wcc) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ix4) this.c).t, "audio/raw");
    }

    public final void e(zo9 zo9Var, zo9 zo9Var2) {
        ((ArrayList) this.c).clear();
        f();
        np9 np9Var = (np9) this.g;
        if (np9Var == null) {
            np9Var = new np9();
            this.g = np9Var;
        }
        if (zo9Var != null) {
            np9Var.b--;
        }
        if (np9Var.b == 0) {
            np9Var.a();
        }
        if (zo9Var2 != null) {
            np9Var.b++;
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
        a((vp9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        vp9 X = RecyclerView.X(view);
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

    public final void i(defpackage.vp9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em2.i(vp9):void");
    }

    public final void j(View view) {
        ep9 ep9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        vp9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (ep9Var = recyclerView.g0) != null && !ep9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            wo6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.vp9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em2.k(int, long):vp9");
    }

    public final void l(vp9 vp9Var) {
        if (vp9Var.q) {
            ((ArrayList) this.d).remove(vp9Var);
        } else {
            ((ArrayList) this.c).remove(vp9Var);
        }
        vp9Var.p = null;
        vp9Var.q = false;
        vp9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        gp9 gp9Var = ((RecyclerView) this.h).y;
        if (gp9Var != null) {
            i = gp9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public em2(ix4 ix4Var, ix4 ix4Var2, int i, int i2, k30 k30Var, c50 c50Var, wcc wccVar, Object obj) {
        this.c = ix4Var;
        this.d = ix4Var2;
        this.a = i;
        this.b = i2;
        this.e = k30Var;
        this.f = c50Var;
        this.g = wccVar;
        this.h = obj;
    }

    public em2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
