package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rj4 extends hc9 {
    public final Context r;
    public final qj4 s = new qj4(this);
    public final uj4 w;

    public rj4(uj4 uj4Var, Context context) {
        this.w = uj4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) uj4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            if (i != 0 && i2 == 0) {
                return 0;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final int R() {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i = 0;
        if (uj4Var.f.isEmpty() || (arrayList.isEmpty() && uj4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !uj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        if (view == null) {
            view = new h95(this.r, null);
            view.setBackgroundColor(xtb.w0(null, xtb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((h95) view).setText(pf6.e0(((t87) ((ArrayList) uj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pd9 pd9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, pd9 pd9Var) {
        boolean z;
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) uj4Var.r.get((String) arrayList.get(i));
            int i4 = pd9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    rka rkaVar = (rka) view;
                    t87 t87Var = (t87) arrayList2.get(i2);
                    if (rkaVar.getMessage() != null && rkaVar.getMessage().e1() == t87Var.e1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                        z2 = true;
                    }
                    rkaVar.E = z2;
                    rkaVar.e();
                    rkaVar.c0 = t87Var;
                    rkaVar.requestLayout();
                    rkaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, rkaVar, t87Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((h95) view).setText(pf6.e0(((t87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        h95 h95Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                ln4 ln4Var = new ln4(context, null);
                ln4Var.setViewType(5);
                ln4Var.setIsSingleCell(true);
                h95Var = ln4Var;
            } else {
                rka rkaVar = new rka(1, null, context);
                rkaVar.setDelegate(this.s);
                h95Var = rkaVar;
            }
        } else {
            h95Var = new h95(context, null);
        }
        return ny6.h(h95Var, h95Var, -1, -2);
    }
}
