package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sh4 extends g99 {
    public final Context r;
    public final rh4 s = new rh4(this);
    public final vh4 w;

    public sh4(vh4 vh4Var, Context context) {
        this.w = vh4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) vh4Var.r.get(arrayList.get(i))).size();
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
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i = 0;
        if (vh4Var.f.isEmpty() || (arrayList.isEmpty() && vh4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vh4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        if (view == null) {
            view = new m65(this.r, null);
            view.setBackgroundColor(pqb.w0(null, pqb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((m65) view).setText(sc6.e0(((y57) ((ArrayList) vh4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, na9 na9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        boolean z;
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vh4Var.r.get((String) arrayList.get(i));
            int i4 = na9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    pha phaVar = (pha) view;
                    y57 y57Var = (y57) arrayList2.get(i2);
                    if (phaVar.getMessage() != null && phaVar.getMessage().e1() == y57Var.e1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vh4Var.N)) {
                        z2 = true;
                    }
                    phaVar.E = z2;
                    phaVar.e();
                    phaVar.c0 = y57Var;
                    phaVar.requestLayout();
                    phaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, phaVar, y57Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((m65) view).setText(sc6.e0(((y57) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        m65 m65Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setViewType(5);
                pl4Var.setIsSingleCell(true);
                m65Var = pl4Var;
            } else {
                pha phaVar = new pha(1, null, context);
                phaVar.setDelegate(this.s);
                m65Var = phaVar;
            }
        } else {
            m65Var = new m65(context, null);
        }
        return uv6.h(m65Var, m65Var, -1, -2);
    }
}
