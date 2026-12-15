package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vk4 extends yf9 {
    public final Context r;
    public final uk4 s = new uk4(this);
    public final yk4 w;

    public vk4(yk4 yk4Var, Context context) {
        this.w = yk4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) yk4Var.r.get(arrayList.get(i))).size();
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
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i = 0;
        if (yk4Var.f.isEmpty() || (arrayList.isEmpty() && yk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !yk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        if (view == null) {
            view = new ub5(this.r, null);
            view.setBackgroundColor(cyb.v0(null, cyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((ub5) view).setText(hi6.e0(((ab7) ((ArrayList) yk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, eh9 eh9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        boolean z;
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) yk4Var.r.get((String) arrayList.get(i));
            int i4 = eh9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    loa loaVar = (loa) view;
                    ab7 ab7Var = (ab7) arrayList2.get(i2);
                    if (loaVar.getMessage() != null && loaVar.getMessage().f1() == ab7Var.f1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && yk4Var.N)) {
                        z2 = true;
                    }
                    loaVar.E = z2;
                    loaVar.e();
                    loaVar.c0 = ab7Var;
                    loaVar.requestLayout();
                    loaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, loaVar, ab7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((ub5) view).setText(hi6.e0(((ab7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ub5 ub5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                qo4 qo4Var = new qo4(context, null);
                qo4Var.setViewType(5);
                qo4Var.setIsSingleCell(true);
                ub5Var = qo4Var;
            } else {
                loa loaVar = new loa(1, null, context);
                loaVar.setDelegate(this.s);
                ub5Var = loaVar;
            }
        } else {
            ub5Var = new ub5(context, null);
        }
        return d37.h(ub5Var, ub5Var, -1, -2);
    }
}
