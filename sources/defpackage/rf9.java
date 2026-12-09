package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class rf9 {
    public cv4 a;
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

    public static int b(ig9 ig9Var) {
        int i = ig9Var.l;
        int i2 = i & 14;
        if (ig9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = ig9Var.d;
            int b = ig9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(ig9 ig9Var, t89 t89Var, t89 t89Var2);

    public boolean c(ig9 ig9Var, List list) {
        return ig9Var.a instanceof zm3;
    }

    public final void d(ig9 ig9Var) {
        cv4 cv4Var = this.a;
        if (cv4Var != null) {
            RecyclerView recyclerView = (RecyclerView) cv4Var.a;
            boolean z = true;
            ig9Var.q(true);
            View view = ig9Var.a;
            if (ig9Var.j != null && ig9Var.k == null) {
                ig9Var.j = null;
            }
            ig9Var.k = null;
            if ((ig9Var.l & 16) == 0) {
                mj2 mj2Var = recyclerView.b;
                recyclerView.D0();
                j37 j37Var = recyclerView.e;
                xi2 xi2Var = (xi2) j37Var.c;
                wl8 wl8Var = (wl8) j37Var.b;
                int indexOfChild = ((RecyclerView) wl8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    j37Var.C0(view);
                } else if (xi2Var.x(indexOfChild)) {
                    xi2Var.z(indexOfChild);
                    j37Var.C0(view);
                    wl8Var.R(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    ig9 V = RecyclerView.V(view);
                    mj2Var.l(V);
                    mj2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && ig9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            he9 he9Var = (he9) arrayList.get(i);
            he9Var.a.n(he9Var.b, he9Var.c, he9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(ig9 ig9Var);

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

    public t89 l(fg9 fg9Var, ig9 ig9Var, int i, List list) {
        t89 t89Var = new t89((byte) 4);
        View view = ig9Var.a;
        t89Var.b = view.getLeft();
        t89Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return t89Var;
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
