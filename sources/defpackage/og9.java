package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class og9 {
    public s89 a;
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

    public static int b(fh9 fh9Var) {
        int i = fh9Var.l;
        int i2 = i & 14;
        if (fh9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = fh9Var.d;
            int b = fh9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(fh9 fh9Var, p99 p99Var, p99 p99Var2);

    public boolean c(fh9 fh9Var, List list) {
        return fh9Var.a instanceof ln3;
    }

    public final void d(fh9 fh9Var) {
        s89 s89Var = this.a;
        if (s89Var != null) {
            RecyclerView recyclerView = (RecyclerView) s89Var.b;
            boolean z = true;
            fh9Var.q(true);
            View view = fh9Var.a;
            if (fh9Var.j != null && fh9Var.k == null) {
                fh9Var.j = null;
            }
            fh9Var.k = null;
            if ((fh9Var.l & 16) == 0) {
                yj2 yj2Var = recyclerView.b;
                recyclerView.E0();
                w37 w37Var = recyclerView.e;
                jj2 jj2Var = (jj2) w37Var.c;
                lx8 lx8Var = (lx8) w37Var.b;
                int indexOfChild = ((RecyclerView) lx8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    w37Var.v0(view);
                } else if (jj2Var.v(indexOfChild)) {
                    jj2Var.x(indexOfChild);
                    w37Var.v0(view);
                    lx8Var.Q(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    fh9 W = RecyclerView.W(view);
                    yj2Var.l(W);
                    yj2Var.i(W);
                }
                recyclerView.F0(!z);
                if (!z && fh9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ef9 ef9Var = (ef9) arrayList.get(i);
            ef9Var.a.d(ef9Var.b, ef9Var.c, ef9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(fh9 fh9Var);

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

    public p99 l(ch9 ch9Var, fh9 fh9Var, int i, List list) {
        p99 p99Var = new p99((byte) 4);
        View view = fh9Var.a;
        p99Var.b = view.getLeft();
        p99Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return p99Var;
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
