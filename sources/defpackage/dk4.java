package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class dk4 extends xd9 {
    public final Context r;
    public final ck4 s = new ck4(this);
    public final gk4 w;

    public dk4(gk4 gk4Var, Context context) {
        this.w = gk4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) gk4Var.r.get(arrayList.get(i))).size();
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
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i = 0;
        if (gk4Var.f.isEmpty() || (arrayList.isEmpty() && gk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !gk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        if (view == null) {
            view = new w95(this.r, null);
            view.setBackgroundColor(svb.x0(null, svb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((w95) view).setText(fg6.e0(((k97) ((ArrayList) gk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ef9 ef9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, ef9 ef9Var) {
        boolean z;
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) gk4Var.r.get((String) arrayList.get(i));
            int i4 = ef9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    kma kmaVar = (kma) view;
                    k97 k97Var = (k97) arrayList2.get(i2);
                    if (kmaVar.getMessage() != null && kmaVar.getMessage().f1() == k97Var.f1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && gk4Var.N)) {
                        z2 = true;
                    }
                    kmaVar.E = z2;
                    kmaVar.e();
                    kmaVar.c0 = k97Var;
                    kmaVar.requestLayout();
                    kmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, kmaVar, k97Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((w95) view).setText(fg6.e0(((k97) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        w95 w95Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setViewType(5);
                wn4Var.setIsSingleCell(true);
                w95Var = wn4Var;
            } else {
                kma kmaVar = new kma(1, null, context);
                kmaVar.setDelegate(this.s);
                w95Var = kmaVar;
            }
        } else {
            w95Var = new w95(context, null);
        }
        return ez6.h(w95Var, w95Var, -1, -2);
    }
}
