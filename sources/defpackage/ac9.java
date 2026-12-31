package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class ac9 {
    public je8 a;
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

    public static int b(rc9 rc9Var) {
        int i = rc9Var.l;
        int i2 = i & 14;
        if (rc9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = rc9Var.d;
            int b = rc9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(rc9 rc9Var, n59 n59Var, n59 n59Var2);

    public boolean c(rc9 rc9Var, List list) {
        return rc9Var.a instanceof gm3;
    }

    public final void d(rc9 rc9Var) {
        je8 je8Var = this.a;
        if (je8Var != null) {
            RecyclerView recyclerView = (RecyclerView) je8Var.b;
            boolean z = true;
            rc9Var.q(true);
            View view = rc9Var.a;
            if (rc9Var.j != null && rc9Var.k == null) {
                rc9Var.j = null;
            }
            rc9Var.k = null;
            if ((rc9Var.l & 16) == 0) {
                xh2 xh2Var = recyclerView.b;
                recyclerView.F0();
                f17 f17Var = recyclerView.e;
                hh2 hh2Var = (hh2) f17Var.c;
                fx6 fx6Var = (fx6) f17Var.b;
                int indexOfChild = ((RecyclerView) fx6Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    f17Var.y0(view);
                } else if (hh2Var.E(indexOfChild)) {
                    hh2Var.H(indexOfChild);
                    f17Var.y0(view);
                    fx6Var.w2(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    rc9 X = RecyclerView.X(view);
                    xh2Var.l(X);
                    xh2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && rc9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sa9 sa9Var = (sa9) arrayList.get(i);
            sa9Var.a.d(sa9Var.b, sa9Var.c, sa9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(rc9 rc9Var);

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

    public n59 l(oc9 oc9Var, rc9 rc9Var, int i, List list) {
        n59 n59Var = new n59((byte) 4);
        View view = rc9Var.a;
        n59Var.b = view.getLeft();
        n59Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return n59Var;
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
