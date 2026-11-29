package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class vi2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public vi2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(xa9 xa9Var, boolean z) {
        RecyclerView.n(xa9Var);
        if (xa9Var.e(16384)) {
            xa9Var.p(0, 16384);
            lkc.l(xa9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            aa9 aa9Var = recyclerView.x;
            if (aa9Var != null) {
                aa9Var.A(xa9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.p(xa9Var);
            }
        }
        xa9Var.t = null;
        pa9 pa9Var = (pa9) this.g;
        if (pa9Var == null) {
            pa9Var = new pa9();
            this.g = pa9Var;
        }
        int i = xa9Var.f;
        ArrayList arrayList = pa9Var.b(i).a;
        if (((oa9) pa9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        xa9Var.o();
        arrayList.add(xa9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ua9 ua9Var = recyclerView.v0;
        if (i >= 0 && i < ua9Var.b()) {
            if (!ua9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = mk9.m(i, "invalid position ", ". State item count is ");
        m.append(ua9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final vi2 c(r10 r10Var) {
        return new vi2((np4) this.c, (np4) this.d, this.a, this.b, r10Var, (k30) this.f, (cvb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((np4) this.c).t, "audio/raw");
    }

    public final void e(aa9 aa9Var, aa9 aa9Var2) {
        ((ArrayList) this.c).clear();
        f();
        pa9 pa9Var = (pa9) this.g;
        if (pa9Var == null) {
            pa9Var = new pa9();
            this.g = pa9Var;
        }
        if (aa9Var != null) {
            pa9Var.b--;
        }
        if (pa9Var.b == 0) {
            pa9Var.a();
        }
        if (aa9Var2 != null) {
            pa9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        qo qoVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = qoVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        qoVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((xa9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        xa9 V = RecyclerView.V(view);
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

    public final void i(defpackage.xa9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi2.i(xa9):void");
    }

    public final void j(View view) {
        fa9 fa9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        xa9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (fa9Var = recyclerView.d0) != null && !fa9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            no5.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.xa9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi2.k(int, long):xa9");
    }

    public final void l(xa9 xa9Var) {
        if (xa9Var.q) {
            ((ArrayList) this.d).remove(xa9Var);
        } else {
            ((ArrayList) this.c).remove(xa9Var);
        }
        xa9Var.p = null;
        xa9Var.q = false;
        xa9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        ia9 ia9Var = ((RecyclerView) this.h).y;
        if (ia9Var != null) {
            i = ia9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public vi2(np4 np4Var, np4 np4Var2, int i, int i2, r10 r10Var, k30 k30Var, cvb cvbVar, Object obj) {
        this.c = np4Var;
        this.d = np4Var2;
        this.a = i;
        this.b = i2;
        this.e = r10Var;
        this.f = k30Var;
        this.g = cvbVar;
        this.h = obj;
    }

    public vi2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
