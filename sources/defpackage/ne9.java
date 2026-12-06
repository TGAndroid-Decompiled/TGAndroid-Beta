package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class ne9 {
    public pm4 a;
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

    public static int b(ef9 ef9Var) {
        int i = ef9Var.l;
        int i2 = i & 14;
        if (ef9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = ef9Var.d;
            int b = ef9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(ef9 ef9Var, n79 n79Var, n79 n79Var2);

    public boolean c(ef9 ef9Var, List list) {
        return ef9Var.a instanceof vm3;
    }

    public final void d(ef9 ef9Var) {
        pm4 pm4Var = this.a;
        if (pm4Var != null) {
            RecyclerView recyclerView = (RecyclerView) pm4Var.a;
            boolean z = true;
            ef9Var.q(true);
            View view = ef9Var.a;
            if (ef9Var.j != null && ef9Var.k == null) {
                ef9Var.j = null;
            }
            ef9Var.k = null;
            if ((ef9Var.l & 16) == 0) {
                ij2 ij2Var = recyclerView.b;
                recyclerView.D0();
                f27 f27Var = recyclerView.e;
                ti2 ti2Var = (ti2) f27Var.c;
                n59 n59Var = (n59) f27Var.b;
                int indexOfChild = ((RecyclerView) n59Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    f27Var.A0(view);
                } else if (ti2Var.x(indexOfChild)) {
                    ti2Var.z(indexOfChild);
                    f27Var.A0(view);
                    n59Var.S(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    ef9 V = RecyclerView.V(view);
                    ij2Var.l(V);
                    ij2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && ef9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cd9 cd9Var = (cd9) arrayList.get(i);
            cd9Var.a.o(cd9Var.b, cd9Var.c, cd9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(ef9 ef9Var);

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

    public n79 l(bf9 bf9Var, ef9 ef9Var, int i, List list) {
        n79 n79Var = new n79((byte) 4);
        View view = ef9Var.a;
        n79Var.b = view.getLeft();
        n79Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return n79Var;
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
