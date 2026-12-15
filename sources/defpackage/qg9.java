package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class qg9 {
    public u89 a;
    public ArrayList b;
    public short c;
    public short d;
    public short e;
    public short f;
    public short g;
    public Interpolator h;
    public Interpolator i;
    public Interpolator j;
    public Interpolator k;
    public short l;

    public static int b(hh9 hh9Var) {
        int i = hh9Var.l;
        int i2 = i & 14;
        if (hh9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = hh9Var.d;
            int b = hh9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(hh9 hh9Var, r99 r99Var, r99 r99Var2);

    public boolean c(hh9 hh9Var, List list) {
        return hh9Var.a instanceof ln3;
    }

    public final void d(hh9 hh9Var) {
        u89 u89Var = this.a;
        if (u89Var != null) {
            RecyclerView recyclerView = (RecyclerView) u89Var.b;
            boolean z = true;
            hh9Var.q(true);
            View view = hh9Var.a;
            if (hh9Var.j != null && hh9Var.k == null) {
                hh9Var.j = null;
            }
            hh9Var.k = null;
            if ((hh9Var.l & 16) == 0) {
                yj2 yj2Var = recyclerView.b;
                recyclerView.E0();
                y37 y37Var = recyclerView.e;
                jj2 jj2Var = (jj2) y37Var.c;
                nx8 nx8Var = (nx8) y37Var.b;
                int indexOfChild = ((RecyclerView) nx8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    y37Var.v0(view);
                } else if (jj2Var.v(indexOfChild)) {
                    jj2Var.x(indexOfChild);
                    y37Var.v0(view);
                    nx8Var.Q(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    hh9 W = RecyclerView.W(view);
                    yj2Var.l(W);
                    yj2Var.i(W);
                }
                recyclerView.F0(!z);
                if (!z && hh9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gf9 gf9Var = (gf9) arrayList.get(i);
            gf9Var.a.d(gf9Var.b, gf9Var.c, gf9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(hh9 hh9Var);

    public abstract void g();

    public long h() {
        return this.c;
    }

    public long i() {
        return Math.max(this.f, this.g);
    }

    public long j() {
        return this.e;
    }

    public abstract boolean k();

    public r99 l(eh9 eh9Var, hh9 hh9Var, int i, List list) {
        r99 r99Var = new r99((byte) 4);
        View view = hh9Var.a;
        r99Var.b = view.getLeft();
        r99Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return r99Var;
    }

    public abstract void m();

    public final void n(long j) {
        ?? r1 = (int) j;
        this.c = r1;
        this.e = r1;
        this.d = r1;
        this.f = r1;
        this.g = r1;
    }

    public final void o(Interpolator interpolator) {
        this.h = interpolator;
        this.i = interpolator;
        this.j = interpolator;
        this.k = interpolator;
    }
}
