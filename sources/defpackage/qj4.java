package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qj4 extends gc9 {
    public final Context r;
    public final pj4 s = new pj4(this);
    public final tj4 w;

    public qj4(tj4 tj4Var, Context context) {
        this.w = tj4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) tj4Var.r.get(arrayList.get(i))).size();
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
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        int i = 0;
        if (tj4Var.f.isEmpty() || (arrayList.isEmpty() && tj4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !tj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        if (view == null) {
            view = new g95(this.r, null);
            view.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((g95) view).setText(of6.e0(((s87) ((ArrayList) tj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, od9 od9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, od9 od9Var) {
        boolean z;
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) tj4Var.r.get((String) arrayList.get(i));
            int i4 = od9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    qka qkaVar = (qka) view;
                    s87 s87Var = (s87) arrayList2.get(i2);
                    if (qkaVar.getMessage() != null && qkaVar.getMessage().e1() == s87Var.e1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && tj4Var.N)) {
                        z2 = true;
                    }
                    qkaVar.E = z2;
                    qkaVar.e();
                    qkaVar.c0 = s87Var;
                    qkaVar.requestLayout();
                    qkaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, qkaVar, s87Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((g95) view).setText(of6.e0(((s87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        g95 g95Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setViewType(5);
                kn4Var.setIsSingleCell(true);
                g95Var = kn4Var;
            } else {
                qka qkaVar = new qka(1, null, context);
                qkaVar.setDelegate(this.s);
                g95Var = qkaVar;
            }
        } else {
            g95Var = new g95(context, null);
        }
        return my6.h(g95Var, g95Var, -1, -2);
    }
}
