package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class fa9 {
    public et8 a;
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

    public static int b(xa9 xa9Var) {
        int i = xa9Var.l;
        int i2 = i & 14;
        if (xa9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = xa9Var.d;
            int b = xa9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(xa9 xa9Var, b39 b39Var, b39 b39Var2);

    public boolean c(xa9 xa9Var, List list) {
        return xa9Var.a instanceof zl3;
    }

    public final void d(xa9 xa9Var) {
        et8 et8Var = this.a;
        if (et8Var != null) {
            RecyclerView recyclerView = (RecyclerView) et8Var.b;
            boolean z = true;
            xa9Var.q(true);
            View view = xa9Var.a;
            if (xa9Var.j != null && xa9Var.k == null) {
                xa9Var.j = null;
            }
            xa9Var.k = null;
            if ((xa9Var.l & 16) == 0) {
                vi2 vi2Var = recyclerView.b;
                recyclerView.B0();
                oz6 oz6Var = recyclerView.e;
                gi2 gi2Var = (gi2) oz6Var.c;
                a54 a54Var = (a54) oz6Var.b;
                int indexOfChild = ((RecyclerView) a54Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    oz6Var.x0(view);
                } else if (gi2Var.x(indexOfChild)) {
                    gi2Var.z(indexOfChild);
                    oz6Var.x0(view);
                    a54Var.W(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    xa9 V = RecyclerView.V(view);
                    vi2Var.l(V);
                    vi2Var.i(V);
                }
                recyclerView.C0(!z);
                if (!z && xa9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s89 s89Var = (s89) arrayList.get(i);
            s89Var.a.m(s89Var.b, s89Var.c, s89Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(xa9 xa9Var);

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

    public b39 l(ua9 ua9Var, xa9 xa9Var, int i, List list) {
        b39 b39Var = new b39((byte) 4);
        View view = xa9Var.a;
        b39Var.b = view.getLeft();
        b39Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return b39Var;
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
