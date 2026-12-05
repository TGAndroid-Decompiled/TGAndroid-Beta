package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bk4 extends od9 {
    public final Context r;
    public final ak4 s = new ak4(this);
    public final ek4 w;

    public bk4(ek4 ek4Var, Context context) {
        this.w = ek4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) ek4Var.r.get(arrayList.get(i))).size();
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
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i = 0;
        if (ek4Var.f.isEmpty() || (arrayList.isEmpty() && ek4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ek4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        if (view == null) {
            view = new q95(this.r, null);
            view.setBackgroundColor(lvb.w0(null, lvb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((q95) view).setText(ag6.e0(((e97) ((ArrayList) ek4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ue9 ue9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, ue9 ue9Var) {
        boolean z;
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ek4Var.r.get((String) arrayList.get(i));
            int i4 = ue9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    yla ylaVar = (yla) view;
                    e97 e97Var = (e97) arrayList2.get(i2);
                    if (ylaVar.getMessage() != null && ylaVar.getMessage().f1() == e97Var.f1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ek4Var.N)) {
                        z2 = true;
                    }
                    ylaVar.E = z2;
                    ylaVar.e();
                    ylaVar.c0 = e97Var;
                    ylaVar.requestLayout();
                    ylaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, ylaVar, e97Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((q95) view).setText(ag6.e0(((e97) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        q95 q95Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setViewType(5);
                vn4Var.setIsSingleCell(true);
                q95Var = vn4Var;
            } else {
                yla ylaVar = new yla(1, null, context);
                ylaVar.setDelegate(this.s);
                q95Var = ylaVar;
            }
        } else {
            q95Var = new q95(context, null);
        }
        return wx6.h(q95Var, q95Var, -1, -2);
    }
}
