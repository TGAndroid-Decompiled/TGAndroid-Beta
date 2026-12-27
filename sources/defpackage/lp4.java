package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lp4 extends jo9 {
    public final Context r;
    public final kp4 s = new kp4(this);
    public final op4 w;

    public lp4(op4 op4Var, Context context) {
        this.w = op4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) op4Var.r.get(arrayList.get(i))).size();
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
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i = 0;
        if (op4Var.f.isEmpty() || (arrayList.isEmpty() && op4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !op4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        if (view == null) {
            view = new mh5(this.r, null);
            view.setBackgroundColor(ord.v0(null, ord.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((mh5) view).setText(qo6.e0(((vh7) ((ArrayList) op4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pp9 pp9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        boolean z;
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) op4Var.r.get((String) arrayList.get(i));
            int i4 = pp9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    uxa uxaVar = (uxa) view;
                    vh7 vh7Var = (vh7) arrayList2.get(i2);
                    if (uxaVar.getMessage() != null && uxaVar.getMessage().i1() == vh7Var.i1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && op4Var.Q)) {
                        z2 = true;
                    }
                    uxaVar.H = z2;
                    uxaVar.e();
                    uxaVar.f0 = vh7Var;
                    uxaVar.requestLayout();
                    uxaVar.getViewTreeObserver().addOnPreDrawListener(new x62(this, uxaVar, vh7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((mh5) view).setText(qo6.e0(((vh7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        mh5 mh5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                it4 it4Var = new it4(context, null);
                it4Var.setViewType(5);
                it4Var.setIsSingleCell(true);
                mh5Var = it4Var;
            } else {
                uxa uxaVar = new uxa(1, null, context);
                uxaVar.setDelegate(this.s);
                mh5Var = uxaVar;
            }
        } else {
            mh5Var = new mh5(context, null);
        }
        return qz6.h(mh5Var, mh5Var, -1, -2);
    }
}
