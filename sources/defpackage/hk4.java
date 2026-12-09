package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class hk4 extends cf9 {
    public final Context r;
    public final gk4 s = new gk4(this);
    public final kk4 w;

    public hk4(kk4 kk4Var, Context context) {
        this.w = kk4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) kk4Var.r.get(arrayList.get(i))).size();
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
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i = 0;
        if (kk4Var.f.isEmpty() || (arrayList.isEmpty() && kk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !kk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (view == null) {
            view = new bb5(this.r, null);
            view.setBackgroundColor(nwb.x0(null, nwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((bb5) view).setText(kh6.e0(((pa7) ((ArrayList) kk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ig9 ig9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, ig9 ig9Var) {
        boolean z;
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = ig9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    gna gnaVar = (gna) view;
                    pa7 pa7Var = (pa7) arrayList2.get(i2);
                    if (gnaVar.getMessage() != null && gnaVar.getMessage().f1() == pa7Var.f1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                        z2 = true;
                    }
                    gnaVar.E = z2;
                    gnaVar.e();
                    gnaVar.c0 = pa7Var;
                    gnaVar.requestLayout();
                    gnaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, gnaVar, pa7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((bb5) view).setText(kh6.e0(((pa7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bb5 bb5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setViewType(5);
                bo4Var.setIsSingleCell(true);
                bb5Var = bo4Var;
            } else {
                gna gnaVar = new gna(1, null, context);
                gnaVar.setDelegate(this.s);
                bb5Var = gnaVar;
            }
        } else {
            bb5Var = new bb5(context, null);
        }
        return j07.h(bb5Var, bb5Var, -1, -2);
    }
}
