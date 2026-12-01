package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class hc9 {
    public xm8 a;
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

    public static int b(zc9 zc9Var) {
        int i = zc9Var.l;
        int i2 = i & 14;
        if (zc9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = zc9Var.d;
            int b = zc9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(zc9 zc9Var, e59 e59Var, e59 e59Var2);

    public boolean c(zc9 zc9Var, List list) {
        return zc9Var.a instanceof wl3;
    }

    public final void d(zc9 zc9Var) {
        xm8 xm8Var = this.a;
        if (xm8Var != null) {
            RecyclerView recyclerView = (RecyclerView) xm8Var.b;
            boolean z = true;
            zc9Var.q(true);
            View view = zc9Var.a;
            if (zc9Var.j != null && zc9Var.k == null) {
                zc9Var.j = null;
            }
            zc9Var.k = null;
            if ((zc9Var.l & 16) == 0) {
                qi2 qi2Var = recyclerView.b;
                recyclerView.D0();
                u07 u07Var = recyclerView.e;
                bi2 bi2Var = (bi2) u07Var.c;
                bc9 bc9Var = (bc9) u07Var.b;
                int indexOfChild = ((RecyclerView) bc9Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    u07Var.C0(view);
                } else if (bi2Var.w(indexOfChild)) {
                    bi2Var.y(indexOfChild);
                    u07Var.C0(view);
                    bc9Var.G(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    zc9 V = RecyclerView.V(view);
                    qi2Var.l(V);
                    qi2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && zc9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ua9 ua9Var = (ua9) arrayList.get(i);
            ua9Var.a.o(ua9Var.b, ua9Var.c, ua9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(zc9 zc9Var);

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

    public e59 l(wc9 wc9Var, zc9 zc9Var, int i, List list) {
        e59 e59Var = new e59((byte) 4);
        View view = zc9Var.a;
        e59Var.b = view.getLeft();
        e59Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return e59Var;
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
