package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class td5 extends ih9 {
    public final byte a;
    public final Object b;

    public td5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd5) obj).h();
                return;
            case 1:
                ((h58) obj).f();
                return;
            case 2:
                ch9 ch9Var = (ch9) obj;
                ch9Var.R0(true);
                if (ch9Var.u2) {
                    ch9Var.u1 = -1;
                    if (ch9Var.X1 == null) {
                        ch9Var.I1.setEmpty();
                    }
                }
                ch9Var.invalidate();
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                recyclerView.y0.f = true;
                boolean z = z21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.s0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(int i, int i2) {
        switch (this.a) {
            case 1:
                ((h58) this.b).m(i + 1, i2);
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 3:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i2 >= 1) {
                    boolean z = z21.a;
                    StringBuilder p = eu2.p("onItemRangeChanged(", i, ", ", i2, ", ");
                    p.append(obj);
                    p.append(")");
                    jaVar.h(p.toString());
                    arrayList.add(jaVar.i(obj, 4, i, i2));
                    jaVar.b |= 4;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.c(i, i2, obj);
                return;
        }
    }

    @Override
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd5) obj).h();
                return;
            case 1:
                ((h58) obj).p(i + 1, i2);
                return;
            case 2:
                ch9 ch9Var = (ch9) obj;
                ch9Var.R0(true);
                View view = ch9Var.t1;
                if (view != null && view.getAlpha() == 0.0f) {
                    ch9Var.u1 = -1;
                    ch9Var.n1();
                    return;
                }
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i2 >= 1) {
                    boolean z = z21.a;
                    jaVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(jaVar.i(null, 1, i, i2));
                    jaVar.b = jaVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd5) obj).h();
                return;
            case 1:
                ((h58) obj).m(i + 1, i2 + 2);
                return;
            case 2:
            default:
                return;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i != i2) {
                    boolean z = z21.a;
                    jaVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(jaVar.i(null, 8, i, i2));
                    jaVar.b = jaVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd5) obj).h();
                return;
            case 1:
                ((h58) obj).q(i + 1, i2);
                return;
            case 2:
                ((ch9) obj).R0(true);
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i2 >= 1) {
                    boolean z = z21.a;
                    jaVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(jaVar.i(null, 2, i, i2));
                    jaVar.b = jaVar.b | 2;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void g() {
        int[] iArr = RecyclerView.U0;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (recyclerView.L && recyclerView.K) {
            fh9 fh9Var = recyclerView.n;
            WeakHashMap weakHashMap = cif.a;
            recyclerView.postOnAnimation(fh9Var);
            return;
        }
        recyclerView.requestLayout();
    }
}
