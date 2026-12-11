package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class if9 {
    public av4 a;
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

    public static int b(zf9 zf9Var) {
        int i = zf9Var.l;
        int i2 = i & 14;
        if (zf9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = zf9Var.d;
            int b = zf9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(zf9 zf9Var, k89 k89Var, k89 k89Var2);

    public boolean c(zf9 zf9Var, List list) {
        return zf9Var.a instanceof ym3;
    }

    public final void d(zf9 zf9Var) {
        av4 av4Var = this.a;
        if (av4Var != null) {
            RecyclerView recyclerView = (RecyclerView) av4Var.a;
            boolean z = true;
            zf9Var.q(true);
            View view = zf9Var.a;
            if (zf9Var.j != null && zf9Var.k == null) {
                zf9Var.j = null;
            }
            zf9Var.k = null;
            if ((zf9Var.l & 16) == 0) {
                mj2 mj2Var = recyclerView.b;
                recyclerView.D0();
                x27 x27Var = recyclerView.e;
                xi2 xi2Var = (xi2) x27Var.c;
                tf8 tf8Var = (tf8) x27Var.b;
                int indexOfChild = ((RecyclerView) tf8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    x27Var.A0(view);
                } else if (xi2Var.x(indexOfChild)) {
                    xi2Var.z(indexOfChild);
                    x27Var.A0(view);
                    tf8Var.X(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    zf9 V = RecyclerView.V(view);
                    mj2Var.l(V);
                    mj2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && zf9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yd9 yd9Var = (yd9) arrayList.get(i);
            yd9Var.a.d(yd9Var.b, yd9Var.c, yd9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(zf9 zf9Var);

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

    public k89 l(wf9 wf9Var, zf9 zf9Var, int i, List list) {
        k89 k89Var = new k89((byte) 4);
        View view = zf9Var.a;
        k89Var.b = view.getLeft();
        k89Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return k89Var;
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
