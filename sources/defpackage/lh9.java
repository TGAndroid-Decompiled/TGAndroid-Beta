package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class lh9 {
    public hj8 a;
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

    public static int b(ci9 ci9Var) {
        int i = ci9Var.l;
        int i2 = i & 14;
        if (ci9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = ci9Var.d;
            int b = ci9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(ci9 ci9Var, ua9 ua9Var, ua9 ua9Var2);

    public boolean c(ci9 ci9Var, List list) {
        return ci9Var.a instanceof yn3;
    }

    public final void d(ci9 ci9Var) {
        hj8 hj8Var = this.a;
        if (hj8Var != null) {
            RecyclerView recyclerView = (RecyclerView) hj8Var.b;
            boolean z = true;
            ci9Var.q(true);
            View view = ci9Var.a;
            if (ci9Var.j != null && ci9Var.k == null) {
                ci9Var.j = null;
            }
            ci9Var.k = null;
            if ((ci9Var.l & 16) == 0) {
                jj2 jj2Var = recyclerView.b;
                recyclerView.F0();
                d57 d57Var = recyclerView.e;
                ui2 ui2Var = (ui2) d57Var.c;
                xa8 xa8Var = (xa8) d57Var.b;
                int indexOfChild = ((RecyclerView) xa8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    d57Var.s0(view);
                } else if (ui2Var.G(indexOfChild)) {
                    ui2Var.I(indexOfChild);
                    d57Var.s0(view);
                    xa8Var.B(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    ci9 X = RecyclerView.X(view);
                    jj2Var.l(X);
                    jj2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && ci9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dg9 dg9Var = (dg9) arrayList.get(i);
            dg9Var.a.d(dg9Var.b, dg9Var.c, dg9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(ci9 ci9Var);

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

    public ua9 l(zh9 zh9Var, ci9 ci9Var, int i, List list) {
        ua9 ua9Var = new ua9((byte) 4);
        View view = ci9Var.a;
        ua9Var.b = view.getLeft();
        ua9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return ua9Var;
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
