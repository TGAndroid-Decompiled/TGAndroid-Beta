package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rp4 extends pn9 {
    public final Context r;
    public final qp4 s = new qp4(this);
    public final vp4 w;

    public rp4(vp4 vp4Var, Context context) {
        this.w = vp4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) vp4Var.r.get(arrayList.get(i))).size();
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
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        int i = 0;
        if (vp4Var.f.isEmpty() || (arrayList.isEmpty() && vp4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vp4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        if (view == null) {
            view = new rh5(this.r, null);
            view.setBackgroundColor(d7c.v0(null, d7c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((rh5) view).setText(uo6.e0(((qh7) ((ArrayList) vp4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vo9 vo9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, vo9 vo9Var) {
        boolean z;
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vp4Var.r.get((String) arrayList.get(i));
            int i4 = vo9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    cxa cxaVar = (cxa) view;
                    qh7 qh7Var = (qh7) arrayList2.get(i2);
                    if (cxaVar.getMessage() != null && cxaVar.getMessage().i1() == qh7Var.i1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vp4Var.Q)) {
                        z2 = true;
                    }
                    cxaVar.H = z2;
                    cxaVar.e();
                    cxaVar.f0 = qh7Var;
                    cxaVar.requestLayout();
                    cxaVar.getViewTreeObserver().addOnPreDrawListener(new c72(this, cxaVar, qh7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((rh5) view).setText(uo6.e0(((qh7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        rh5 rh5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setViewType(5);
                nt4Var.setIsSingleCell(true);
                rh5Var = nt4Var;
            } else {
                cxa cxaVar = new cxa(1, null, context);
                cxaVar.setDelegate(this.s);
                rh5Var = cxaVar;
            }
        } else {
            rh5Var = new rh5(context, null);
        }
        return jz6.h(rh5Var, rh5Var, -1, -2);
    }
}
