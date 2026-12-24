package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class ep9 {
    public zp8 a;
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

    public static int b(vp9 vp9Var) {
        int i = vp9Var.l;
        int i2 = i & 14;
        if (vp9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = vp9Var.d;
            int b = vp9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(vp9 vp9Var, gi9 gi9Var, gi9 gi9Var2);

    public boolean c(vp9 vp9Var, List list) {
        return vp9Var.a instanceof er3;
    }

    public final void d(vp9 vp9Var) {
        zp8 zp8Var = this.a;
        if (zp8Var != null) {
            RecyclerView recyclerView = (RecyclerView) zp8Var.b;
            boolean z = true;
            vp9Var.q(true);
            View view = vp9Var.a;
            if (vp9Var.j != null && vp9Var.k == null) {
                vp9Var.j = null;
            }
            vp9Var.k = null;
            if ((vp9Var.l & 16) == 0) {
                em2 em2Var = recyclerView.b;
                recyclerView.F0();
                bb7 bb7Var = recyclerView.e;
                pl2 pl2Var = (pl2) bb7Var.c;
                eg9 eg9Var = (eg9) bb7Var.b;
                int indexOfChild = ((RecyclerView) eg9Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    bb7Var.E0(view);
                } else if (pl2Var.F(indexOfChild)) {
                    pl2Var.H(indexOfChild);
                    bb7Var.E0(view);
                    eg9Var.j0(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    vp9 X = RecyclerView.X(view);
                    em2Var.l(X);
                    em2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && vp9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            vn9 vn9Var = (vn9) arrayList.get(i);
            vn9Var.a.d(vn9Var.b, vn9Var.c, vn9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(vp9 vp9Var);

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

    public gi9 l(sp9 sp9Var, vp9 vp9Var, int i, List list) {
        gi9 gi9Var = new gi9((byte) 4);
        View view = vp9Var.a;
        gi9Var.b = view.getLeft();
        gi9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return gi9Var;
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
