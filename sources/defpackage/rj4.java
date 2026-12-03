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
            view = new i95(this.r, null);
            view.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((i95) view).setText(qf6.e0(((u87) ((ArrayList) uj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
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
                    u87 u87Var = (u87) arrayList2.get(i2);
                    if (rkaVar.getMessage() != null && rkaVar.getMessage().f1() == u87Var.f1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                        z2 = true;
                    }
                    rkaVar.E = z2;
                    rkaVar.e();
                    rkaVar.c0 = u87Var;
                    rkaVar.requestLayout();
                    rkaVar.getViewTreeObserver().addOnPreDrawListener(new b52(this, rkaVar, u87Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((i95) view).setText(qf6.e0(((u87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        i95 i95Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                mn4 mn4Var = new mn4(context, null);
                mn4Var.setViewType(5);
                mn4Var.setIsSingleCell(true);
                i95Var = mn4Var;
            } else {
                rka rkaVar = new rka(1, null, context);
                rkaVar.setDelegate(this.s);
                i95Var = rkaVar;
            }
        } else {
            i95Var = new i95(context, null);
        }
        return x07.h(i95Var, i95Var, -1, -2);
    }
}
