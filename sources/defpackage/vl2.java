package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class vl2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public vl2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(pp9 pp9Var, boolean z) {
        RecyclerView.p(pp9Var);
        if (pp9Var.e(16384)) {
            pp9Var.p(0, 16384);
            sne.l(pp9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            to9 to9Var = recyclerView.x;
            if (to9Var != null) {
                to9Var.A(pp9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.B(pp9Var);
            }
        }
        pp9Var.t = null;
        hp9 hp9Var = (hp9) this.g;
        if (hp9Var == null) {
            hp9Var = new hp9();
            this.g = hp9Var;
        }
        int i = pp9Var.f;
        ArrayList arrayList = hp9Var.b(i).a;
        if (((gp9) hp9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        pp9Var.o();
        arrayList.add(pp9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        mp9 mp9Var = recyclerView.y0;
        if (i >= 0 && i < mp9Var.b()) {
            if (!mp9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = ayb.l(i, "invalid position ", ". State item count is ");
        l.append(mp9Var.b());
        l.append(recyclerView.F());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final vl2 c(i30 i30Var) {
        return new vl2((cx4) this.c, (cx4) this.d, this.a, this.b, i30Var, (a50) this.f, (awd) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((cx4) this.c).t, "audio/raw");
    }

    public final void e(to9 to9Var, to9 to9Var2) {
        ((ArrayList) this.c).clear();
        f();
        hp9 hp9Var = (hp9) this.g;
        if (hp9Var == null) {
            hp9Var = new hp9();
            this.g = hp9Var;
        }
        if (to9Var != null) {
            hp9Var.b--;
        }
        if (hp9Var.b == 0) {
            hp9Var.a();
        }
        if (to9Var2 != null) {
            hp9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        pp ppVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = ppVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        ppVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((pp9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        pp9 X = RecyclerView.X(view);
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

    public final void i(defpackage.pp9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.i(pp9):void");
    }

    public final void j(View view) {
        yo9 yo9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        pp9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (yo9Var = recyclerView.g0) != null && !yo9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            po6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.pp9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.k(int, long):pp9");
    }

    public final void l(pp9 pp9Var) {
        if (pp9Var.q) {
            ((ArrayList) this.d).remove(pp9Var);
        } else {
            ((ArrayList) this.c).remove(pp9Var);
        }
        pp9Var.p = null;
        pp9Var.q = false;
        pp9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        ap9 ap9Var = ((RecyclerView) this.h).y;
        if (ap9Var != null) {
            i = ap9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public vl2(cx4 cx4Var, cx4 cx4Var2, int i, int i2, i30 i30Var, a50 a50Var, awd awdVar, Object obj) {
        this.c = cx4Var;
        this.d = cx4Var2;
        this.a = i;
        this.b = i2;
        this.e = i30Var;
        this.f = a50Var;
        this.g = awdVar;
        this.h = obj;
    }

    public vl2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
