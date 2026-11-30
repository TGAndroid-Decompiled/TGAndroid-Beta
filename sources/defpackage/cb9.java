package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class cb9 {
    public du8 a;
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

    public static int b(ub9 ub9Var) {
        int i = ub9Var.l;
        int i2 = i & 14;
        if (ub9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = ub9Var.d;
            int b = ub9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(ub9 ub9Var, a49 a49Var, a49 a49Var2);

    public boolean c(ub9 ub9Var, List list) {
        return ub9Var.a instanceof el3;
    }

    public final void d(ub9 ub9Var) {
        du8 du8Var = this.a;
        if (du8Var != null) {
            RecyclerView recyclerView = (RecyclerView) du8Var.b;
            boolean z = true;
            ub9Var.q(true);
            View view = ub9Var.a;
            if (ub9Var.j != null && ub9Var.k == null) {
                ub9Var.j = null;
            }
            ub9Var.k = null;
            if ((ub9Var.l & 16) == 0) {
                xh2 xh2Var = recyclerView.b;
                recyclerView.C0();
                wz6 wz6Var = recyclerView.e;
                ih2 ih2Var = (ih2) wz6Var.c;
                h44 h44Var = (h44) wz6Var.b;
                int indexOfChild = ((RecyclerView) h44Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    wz6Var.x0(view);
                } else if (ih2Var.x(indexOfChild)) {
                    ih2Var.z(indexOfChild);
                    wz6Var.x0(view);
                    h44Var.W(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    ub9 V = RecyclerView.V(view);
                    xh2Var.l(V);
                    xh2Var.i(V);
                }
                recyclerView.D0(!z);
                if (!z && ub9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r99 r99Var = (r99) arrayList.get(i);
            r99Var.a.k(r99Var.b, r99Var.c, r99Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(ub9 ub9Var);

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

    public a49 l(rb9 rb9Var, ub9 ub9Var, int i, List list) {
        a49 a49Var = new a49((byte) 4);
        View view = ub9Var.a;
        a49Var.b = view.getLeft();
        a49Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return a49Var;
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
