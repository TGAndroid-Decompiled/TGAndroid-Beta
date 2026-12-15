package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class ng9 {
    public r89 a;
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

    public static int b(eh9 eh9Var) {
        int i = eh9Var.l;
        int i2 = i & 14;
        if (eh9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = eh9Var.d;
            int b = eh9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(eh9 eh9Var, o99 o99Var, o99 o99Var2);

    public boolean c(eh9 eh9Var, List list) {
        return eh9Var.a instanceof ln3;
    }

    public final void d(eh9 eh9Var) {
        r89 r89Var = this.a;
        if (r89Var != null) {
            RecyclerView recyclerView = (RecyclerView) r89Var.b;
            boolean z = true;
            eh9Var.q(true);
            View view = eh9Var.a;
            if (eh9Var.j != null && eh9Var.k == null) {
                eh9Var.j = null;
            }
            eh9Var.k = null;
            if ((eh9Var.l & 16) == 0) {
                yj2 yj2Var = recyclerView.b;
                recyclerView.E0();
                v37 v37Var = recyclerView.e;
                jj2 jj2Var = (jj2) v37Var.c;
                kx8 kx8Var = (kx8) v37Var.b;
                int indexOfChild = ((RecyclerView) kx8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    v37Var.v0(view);
                } else if (jj2Var.v(indexOfChild)) {
                    jj2Var.x(indexOfChild);
                    v37Var.v0(view);
                    kx8Var.Q(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    eh9 W = RecyclerView.W(view);
                    yj2Var.l(W);
                    yj2Var.i(W);
                }
                recyclerView.F0(!z);
                if (!z && eh9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            df9 df9Var = (df9) arrayList.get(i);
            df9Var.a.d(df9Var.b, df9Var.c, df9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(eh9 eh9Var);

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

    public o99 l(bh9 bh9Var, eh9 eh9Var, int i, List list) {
        o99 o99Var = new o99((byte) 4);
        View view = eh9Var.a;
        o99Var.b = view.getLeft();
        o99Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return o99Var;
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
