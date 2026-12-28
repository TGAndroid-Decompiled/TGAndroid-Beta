package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rl4 extends ff9 {
    public final Context r;
    public final ae3 s = new ae3(this, (byte) 5);
    public final ul4 w;

    public rl4(ul4 ul4Var, Context context) {
        this.w = ul4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) ul4Var.r.get(arrayList.get(i))).size();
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
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        int i = 0;
        if (ul4Var.f.isEmpty() || (arrayList.isEmpty() && ul4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ul4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        if (view == null) {
            view = new id5(this.r, null);
            view.setBackgroundColor(aje.v0(null, aje.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((id5) view).setText(ki6.e0(((xa7) ((ArrayList) ul4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, kg9 kg9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, kg9 kg9Var) {
        boolean z;
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ul4Var.r.get((String) arrayList.get(i));
            int i4 = kg9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    kna knaVar = (kna) view;
                    xa7 xa7Var = (xa7) arrayList2.get(i2);
                    if (knaVar.getMessage() != null && knaVar.getMessage().j1() == xa7Var.j1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ul4Var.Q)) {
                        z2 = true;
                    }
                    knaVar.H = z2;
                    knaVar.e();
                    knaVar.f0 = xa7Var;
                    knaVar.requestLayout();
                    knaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, knaVar, xa7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((id5) view).setText(ki6.e0(((xa7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        id5 id5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                kp4 kp4Var = new kp4(context, null);
                kp4Var.setViewType(5);
                kp4Var.setIsSingleCell(true);
                id5Var = kp4Var;
            } else {
                kna knaVar = new kna(1, null, context);
                knaVar.setDelegate(this.s);
                id5Var = knaVar;
            }
        } else {
            id5Var = new id5(context, null);
        }
        return ss6.i(id5Var, id5Var, -1, -2);
    }
}
