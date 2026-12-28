package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class tf9 {
    public ph8 a;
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

    public static int b(kg9 kg9Var) {
        int i = kg9Var.l;
        int i2 = i & 14;
        if (kg9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = kg9Var.d;
            int b = kg9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(kg9 kg9Var, b99 b99Var, b99 b99Var2);

    public boolean c(kg9 kg9Var, List list) {
        return kg9Var.a instanceof xn3;
    }

    public final void d(kg9 kg9Var) {
        ph8 ph8Var = this.a;
        if (ph8Var != null) {
            RecyclerView recyclerView = (RecyclerView) ph8Var.b;
            boolean z = true;
            kg9Var.q(true);
            View view = kg9Var.a;
            if (kg9Var.j != null && kg9Var.k == null) {
                kg9Var.j = null;
            }
            kg9Var.k = null;
            if ((kg9Var.l & 16) == 0) {
                ij2 ij2Var = recyclerView.b;
                recyclerView.F0();
                w37 w37Var = recyclerView.e;
                ti2 ti2Var = (ti2) w37Var.c;
                f98 f98Var = (f98) w37Var.b;
                int indexOfChild = ((RecyclerView) f98Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    w37Var.s0(view);
                } else if (ti2Var.G(indexOfChild)) {
                    ti2Var.I(indexOfChild);
                    w37Var.s0(view);
                    f98Var.B(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    kg9 X = RecyclerView.X(view);
                    ij2Var.l(X);
                    ij2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && kg9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            le9 le9Var = (le9) arrayList.get(i);
            le9Var.a.d(le9Var.b, le9Var.c, le9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(kg9 kg9Var);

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

    public b99 l(hg9 hg9Var, kg9 kg9Var, int i, List list) {
        b99 b99Var = new b99((byte) 4);
        View view = kg9Var.a;
        b99Var.b = view.getLeft();
        b99Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return b99Var;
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
