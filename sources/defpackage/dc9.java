package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class dc9 {
    public tm8 a;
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

    public static int b(vc9 vc9Var) {
        int i = vc9Var.l;
        int i2 = i & 14;
        if (vc9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = vc9Var.d;
            int b = vc9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(vc9 vc9Var, z49 z49Var, z49 z49Var2);

    public boolean c(vc9 vc9Var, List list) {
        return vc9Var.a instanceof wl3;
    }

    public final void d(vc9 vc9Var) {
        tm8 tm8Var = this.a;
        if (tm8Var != null) {
            RecyclerView recyclerView = (RecyclerView) tm8Var.b;
            boolean z = true;
            vc9Var.q(true);
            View view = vc9Var.a;
            if (vc9Var.j != null && vc9Var.k == null) {
                vc9Var.j = null;
            }
            vc9Var.k = null;
            if ((vc9Var.l & 16) == 0) {
                qi2 qi2Var = recyclerView.b;
                recyclerView.D0();
                u07 u07Var = recyclerView.e;
                bi2 bi2Var = (bi2) u07Var.c;
                xb9 xb9Var = (xb9) u07Var.b;
                int indexOfChild = ((RecyclerView) xb9Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    u07Var.C0(view);
                } else if (bi2Var.w(indexOfChild)) {
                    bi2Var.y(indexOfChild);
                    u07Var.C0(view);
                    xb9Var.G(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    vc9 V = RecyclerView.V(view);
                    qi2Var.l(V);
                    qi2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && vc9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qa9 qa9Var = (qa9) arrayList.get(i);
            qa9Var.a.n(qa9Var.b, qa9Var.c, qa9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(vc9 vc9Var);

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

    public z49 l(sc9 sc9Var, vc9 vc9Var, int i, List list) {
        z49 z49Var = new z49((byte) 4);
        View view = vc9Var.a;
        z49Var.b = view.getLeft();
        z49Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return z49Var;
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
