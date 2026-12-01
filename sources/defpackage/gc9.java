package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class gc9 {
    public wm8 a;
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

    public static int b(yc9 yc9Var) {
        int i = yc9Var.l;
        int i2 = i & 14;
        if (yc9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = yc9Var.d;
            int b = yc9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(yc9 yc9Var, c59 c59Var, c59 c59Var2);

    public boolean c(yc9 yc9Var, List list) {
        return yc9Var.a instanceof wl3;
    }

    public final void d(yc9 yc9Var) {
        wm8 wm8Var = this.a;
        if (wm8Var != null) {
            RecyclerView recyclerView = (RecyclerView) wm8Var.b;
            boolean z = true;
            yc9Var.q(true);
            View view = yc9Var.a;
            if (yc9Var.j != null && yc9Var.k == null) {
                yc9Var.j = null;
            }
            yc9Var.k = null;
            if ((yc9Var.l & 16) == 0) {
                qi2 qi2Var = recyclerView.b;
                recyclerView.D0();
                v07 v07Var = recyclerView.e;
                bi2 bi2Var = (bi2) v07Var.c;
                ac9 ac9Var = (ac9) v07Var.b;
                int indexOfChild = ((RecyclerView) ac9Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    v07Var.C0(view);
                } else if (bi2Var.w(indexOfChild)) {
                    bi2Var.y(indexOfChild);
                    v07Var.C0(view);
                    ac9Var.G(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    yc9 V = RecyclerView.V(view);
                    qi2Var.l(V);
                    qi2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && yc9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ta9 ta9Var = (ta9) arrayList.get(i);
            ta9Var.a.n(ta9Var.b, ta9Var.c, ta9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(yc9 yc9Var);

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

    public c59 l(vc9 vc9Var, yc9 yc9Var, int i, List list) {
        c59 c59Var = new c59((byte) 4);
        View view = yc9Var.a;
        c59Var.b = view.getLeft();
        c59Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return c59Var;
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
