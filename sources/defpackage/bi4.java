package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bi4 extends p99 {
    public final Context r;
    public final ai4 s = new ai4(this);
    public final fi4 w;

    public bi4(fi4 fi4Var, Context context) {
        this.w = fi4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) fi4Var.r.get(arrayList.get(i))).size();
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
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i = 0;
        if (fi4Var.f.isEmpty() || (arrayList.isEmpty() && fi4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !fi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        if (view == null) {
            view = new h75(this.r, null);
            view.setBackgroundColor(brb.w0(null, brb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((h75) view).setText(nd6.e0(((s67) ((ArrayList) fi4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, xa9 xa9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, xa9 xa9Var) {
        boolean z;
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) fi4Var.r.get((String) arrayList.get(i));
            int i4 = xa9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    wha whaVar = (wha) view;
                    s67 s67Var = (s67) arrayList2.get(i2);
                    if (whaVar.getMessage() != null && whaVar.getMessage().e1() == s67Var.e1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && fi4Var.N)) {
                        z2 = true;
                    }
                    whaVar.E = z2;
                    whaVar.e();
                    whaVar.c0 = s67Var;
                    whaVar.requestLayout();
                    whaVar.getViewTreeObserver().addOnPreDrawListener(new t42(this, whaVar, s67Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((h75) view).setText(nd6.e0(((s67) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        h75 h75Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setViewType(5);
                xl4Var.setIsSingleCell(true);
                h75Var = xl4Var;
            } else {
                wha whaVar = new wha(1, null, context);
                whaVar.setDelegate(this.s);
                h75Var = whaVar;
            }
        } else {
            h75Var = new h75(context, null);
        }
        return ow6.h(h75Var, h75Var, -1, -2);
    }
}
