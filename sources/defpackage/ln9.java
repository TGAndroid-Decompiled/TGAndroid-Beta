package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class ln9 {
    public pf9 a;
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

    public static int b(co9 co9Var) {
        int i = co9Var.l;
        int i2 = i & 14;
        if (co9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = co9Var.d;
            int b = co9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(co9 co9Var, mg9 mg9Var, mg9 mg9Var2);

    public boolean c(co9 co9Var, List list) {
        return co9Var.a instanceof zp3;
    }

    public final void d(co9 co9Var) {
        pf9 pf9Var = this.a;
        if (pf9Var != null) {
            RecyclerView recyclerView = (RecyclerView) pf9Var.b;
            boolean z = true;
            co9Var.q(true);
            View view = co9Var.a;
            if (co9Var.j != null && co9Var.k == null) {
                co9Var.j = null;
            }
            co9Var.k = null;
            if ((co9Var.l & 16) == 0) {
                bl2 bl2Var = recyclerView.b;
                recyclerView.F0();
                p97 p97Var = recyclerView.e;
                mk2 mk2Var = (mk2) p97Var.c;
                kf8 kf8Var = (kf8) p97Var.b;
                int indexOfChild = ((RecyclerView) kf8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    p97Var.D0(view);
                } else if (mk2Var.F(indexOfChild)) {
                    mk2Var.H(indexOfChild);
                    p97Var.D0(view);
                    kf8Var.W(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    co9 X = RecyclerView.X(view);
                    bl2Var.l(X);
                    bl2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && co9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bm9 bm9Var = (bm9) arrayList.get(i);
            bm9Var.a.d(bm9Var.b, bm9Var.c, bm9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(co9 co9Var);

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

    public mg9 l(zn9 zn9Var, co9 co9Var, int i, List list) {
        mg9 mg9Var = new mg9((byte) 4);
        View view = co9Var.a;
        mg9Var.b = view.getLeft();
        mg9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return mg9Var;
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
