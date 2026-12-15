package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class fc5 extends lg9 {
    public final byte a;
    public final Object b;

    public fc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gc5) obj).f();
                return;
            case 1:
                ((g38) obj).f();
                return;
            case 2:
                eg9 eg9Var = (eg9) obj;
                eg9Var.Q0(true);
                if (eg9Var.r2) {
                    eg9Var.r1 = -1;
                    if (eg9Var.U1 == null) {
                        eg9Var.F1.setEmpty();
                    }
                }
                eg9Var.invalidate();
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                recyclerView.v0.f = true;
                boolean z = o21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.r0(true);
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
                ((g38) this.b).m(i + 1, i2);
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
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    StringBuilder n = zu2.n("onItemRangeChanged(", i, ", ", i2, ", ");
                    n.append(obj);
                    n.append(")");
                    laVar.h(n.toString());
                    arrayList.add(laVar.i(obj, 4, i, i2));
                    laVar.b |= 4;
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
                ((gc5) obj).f();
                return;
            case 1:
                ((g38) obj).p(i + 1, i2);
                return;
            case 2:
                eg9 eg9Var = (eg9) obj;
                eg9Var.Q0(true);
                View view = eg9Var.q1;
                if (view != null && view.getAlpha() == 0.0f) {
                    eg9Var.r1 = -1;
                    eg9Var.m1();
                    return;
                }
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    laVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(laVar.i(null, 1, i, i2));
                    laVar.b = laVar.b | 1;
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
                ((gc5) obj).f();
                return;
            case 1:
                ((g38) obj).m(i + 1, i2 + 2);
                return;
            case 2:
            default:
                return;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i != i2) {
                    boolean z = o21.a;
                    laVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(laVar.i(null, 8, i, i2));
                    laVar.b = laVar.b | 8;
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
                ((gc5) obj).f();
                return;
            case 1:
                ((g38) obj).q(i + 1, i2);
                return;
            case 2:
                ((eg9) obj).Q0(true);
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    laVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(laVar.i(null, 2, i, i2));
                    laVar.b = laVar.b | 2;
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
        int[] iArr = RecyclerView.R0;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (recyclerView.I && recyclerView.H) {
            ig9 ig9Var = recyclerView.n;
            WeakHashMap weakHashMap = trc.a;
            recyclerView.postOnAnimation(ig9Var);
            return;
        }
        recyclerView.requestLayout();
    }
}
