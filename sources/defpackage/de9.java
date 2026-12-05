package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class de9 {
    public mc9 a;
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

    public static int b(ue9 ue9Var) {
        int i = ue9Var.l;
        int i2 = i & 14;
        if (ue9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = ue9Var.d;
            int b = ue9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(ue9 ue9Var, e79 e79Var, e79 e79Var2);

    public boolean c(ue9 ue9Var, List list) {
        return ue9Var.a instanceof pm3;
    }

    public final void d(ue9 ue9Var) {
        mc9 mc9Var = this.a;
        if (mc9Var != null) {
            RecyclerView recyclerView = (RecyclerView) mc9Var.b;
            boolean z = true;
            ue9Var.q(true);
            View view = ue9Var.a;
            if (ue9Var.j != null && ue9Var.k == null) {
                ue9Var.j = null;
            }
            ue9Var.k = null;
            if ((ue9Var.l & 16) == 0) {
                dj2 dj2Var = recyclerView.b;
                recyclerView.D0();
                z17 z17Var = recyclerView.e;
                oi2 oi2Var = (oi2) z17Var.c;
                e59 e59Var = (e59) z17Var.b;
                int indexOfChild = ((RecyclerView) e59Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    z17Var.C0(view);
                } else if (oi2Var.x(indexOfChild)) {
                    oi2Var.z(indexOfChild);
                    z17Var.C0(view);
                    e59Var.O(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    ue9 V = RecyclerView.V(view);
                    dj2Var.l(V);
                    dj2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && ue9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            uc9 uc9Var = (uc9) arrayList.get(i);
            uc9Var.a.n(uc9Var.b, uc9Var.c, uc9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(ue9 ue9Var);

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

    public e79 l(re9 re9Var, ue9 ue9Var, int i, List list) {
        e79 e79Var = new e79((byte) 4);
        View view = ue9Var.a;
        e79Var.b = view.getLeft();
        e79Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return e79Var;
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
