package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class li9 {
    public k59 a;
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

    public static int b(cj9 cj9Var) {
        int i = cj9Var.l;
        int i2 = i & 14;
        if (cj9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = cj9Var.d;
            int b = cj9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(cj9 cj9Var, mb9 mb9Var, mb9 mb9Var2);

    public boolean c(cj9 cj9Var, List list) {
        return cj9Var.a instanceof ln3;
    }

    public final void d(cj9 cj9Var) {
        k59 k59Var = this.a;
        if (k59Var != null) {
            RecyclerView recyclerView = (RecyclerView) k59Var.b;
            boolean z = true;
            cj9Var.q(true);
            View view = cj9Var.a;
            if (cj9Var.j != null && cj9Var.k == null) {
                cj9Var.j = null;
            }
            cj9Var.k = null;
            if ((cj9Var.l & 16) == 0) {
                yj2 yj2Var = recyclerView.b;
                recyclerView.F0();
                b57 b57Var = recyclerView.e;
                jj2 jj2Var = (jj2) b57Var.c;
                wh8 wh8Var = (wh8) b57Var.b;
                int indexOfChild = ((RecyclerView) wh8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    b57Var.z0(view);
                } else if (jj2Var.u(indexOfChild)) {
                    jj2Var.w(indexOfChild);
                    b57Var.z0(view);
                    wh8Var.q0(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    cj9 X = RecyclerView.X(view);
                    yj2Var.l(X);
                    yj2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && cj9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bh9 bh9Var = (bh9) arrayList.get(i);
            bh9Var.a.d(bh9Var.b, bh9Var.c, bh9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(cj9 cj9Var);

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

    public mb9 l(zi9 zi9Var, cj9 cj9Var, int i, List list) {
        mb9 mb9Var = new mb9((byte) 4);
        View view = cj9Var.a;
        mb9Var.b = view.getLeft();
        mb9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return mb9Var;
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
