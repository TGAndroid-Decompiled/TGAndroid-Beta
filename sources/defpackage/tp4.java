package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tp4 extends po9 {
    public final Context r;
    public final sp4 s = new sp4(this);
    public final xp4 w;

    public tp4(xp4 xp4Var, Context context) {
        this.w = xp4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) xp4Var.r.get(arrayList.get(i))).size();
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
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        int i = 0;
        if (xp4Var.f.isEmpty() || (arrayList.isEmpty() && xp4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !xp4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        if (view == null) {
            view = new vh5(this.r, null);
            view.setBackgroundColor(l8c.v0(null, l8c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((vh5) view).setText(xo6.e0(((fi7) ((ArrayList) xp4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vp9 vp9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, vp9 vp9Var) {
        boolean z;
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) xp4Var.r.get((String) arrayList.get(i));
            int i4 = vp9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    dya dyaVar = (dya) view;
                    fi7 fi7Var = (fi7) arrayList2.get(i2);
                    if (dyaVar.getMessage() != null && dyaVar.getMessage().i1() == fi7Var.i1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && xp4Var.Q)) {
                        z2 = true;
                    }
                    dyaVar.H = z2;
                    dyaVar.e();
                    dyaVar.f0 = fi7Var;
                    dyaVar.requestLayout();
                    dyaVar.getViewTreeObserver().addOnPreDrawListener(new e72(this, dyaVar, fi7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((vh5) view).setText(xo6.e0(((fi7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        vh5 vh5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setViewType(5);
                pt4Var.setIsSingleCell(true);
                vh5Var = pt4Var;
            } else {
                dya dyaVar = new dya(1, null, context);
                dyaVar.setDelegate(this.s);
                vh5Var = dyaVar;
            }
        } else {
            vh5Var = new vh5(context, null);
        }
        return yz6.g(vh5Var, vh5Var, -1, -2);
    }
}
