package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class eo9 {
    public ap8 a;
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

    public static int b(vo9 vo9Var) {
        int i = vo9Var.l;
        int i2 = i & 14;
        if (vo9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = vo9Var.d;
            int b = vo9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(vo9 vo9Var, gh9 gh9Var, gh9 gh9Var2);

    public boolean c(vo9 vo9Var, List list) {
        return vo9Var.a instanceof cr3;
    }

    public final void d(vo9 vo9Var) {
        ap8 ap8Var = this.a;
        if (ap8Var != null) {
            RecyclerView recyclerView = (RecyclerView) ap8Var.b;
            boolean z = true;
            vo9Var.q(true);
            View view = vo9Var.a;
            if (vo9Var.j != null && vo9Var.k == null) {
                vo9Var.j = null;
            }
            vo9Var.k = null;
            if ((vo9Var.l & 16) == 0) {
                cm2 cm2Var = recyclerView.b;
                recyclerView.F0();
                ma7 ma7Var = recyclerView.e;
                nl2 nl2Var = (nl2) ma7Var.c;
                ef9 ef9Var = (ef9) ma7Var.b;
                int indexOfChild = ((RecyclerView) ef9Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    ma7Var.E0(view);
                } else if (nl2Var.F(indexOfChild)) {
                    nl2Var.H(indexOfChild);
                    ma7Var.E0(view);
                    ef9Var.j0(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    vo9 X = RecyclerView.X(view);
                    cm2Var.l(X);
                    cm2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && vo9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            vm9 vm9Var = (vm9) arrayList.get(i);
            vm9Var.a.d(vm9Var.b, vm9Var.c, vm9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(vo9 vo9Var);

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

    public gh9 l(so9 so9Var, vo9 vo9Var, int i, List list) {
        gh9 gh9Var = new gh9((byte) 4);
        View view = vo9Var.a;
        gh9Var.b = view.getLeft();
        gh9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return gh9Var;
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
