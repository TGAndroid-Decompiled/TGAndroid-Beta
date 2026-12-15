package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class kg9 {
    public o89 a;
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

    public static int b(bh9 bh9Var) {
        int i = bh9Var.l;
        int i2 = i & 14;
        if (bh9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = bh9Var.d;
            int b = bh9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(bh9 bh9Var, l99 l99Var, l99 l99Var2);

    public boolean c(bh9 bh9Var, List list) {
        return bh9Var.a instanceof ln3;
    }

    public final void d(bh9 bh9Var) {
        o89 o89Var = this.a;
        if (o89Var != null) {
            RecyclerView recyclerView = (RecyclerView) o89Var.b;
            boolean z = true;
            bh9Var.q(true);
            View view = bh9Var.a;
            if (bh9Var.j != null && bh9Var.k == null) {
                bh9Var.j = null;
            }
            bh9Var.k = null;
            if ((bh9Var.l & 16) == 0) {
                yj2 yj2Var = recyclerView.b;
                recyclerView.E0();
                s37 s37Var = recyclerView.e;
                jj2 jj2Var = (jj2) s37Var.c;
                hx8 hx8Var = (hx8) s37Var.b;
                int indexOfChild = ((RecyclerView) hx8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    s37Var.v0(view);
                } else if (jj2Var.v(indexOfChild)) {
                    jj2Var.x(indexOfChild);
                    s37Var.v0(view);
                    hx8Var.Q(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    bh9 W = RecyclerView.W(view);
                    yj2Var.l(W);
                    yj2Var.i(W);
                }
                recyclerView.F0(!z);
                if (!z && bh9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            af9 af9Var = (af9) arrayList.get(i);
            af9Var.a.d(af9Var.b, af9Var.c, af9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(bh9 bh9Var);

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

    public l99 l(yg9 yg9Var, bh9 bh9Var, int i, List list) {
        l99 l99Var = new l99((byte) 4);
        View view = bh9Var.a;
        l99Var.b = view.getLeft();
        l99Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return l99Var;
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
