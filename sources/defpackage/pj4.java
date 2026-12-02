package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class pj4 extends hc9 {
    public final Context r;
    public final byte s;
    public final uj4 w;

    public pj4(uj4 uj4Var, Context context, int i) {
        this.w = uj4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) uj4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        if (b != 2 && b != 4) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int R() {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !uj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        if (view == null) {
            view = new h95(this.r, null);
            view.setBackgroundColor(xtb.w0(null, xtb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            h95 h95Var = (h95) view;
            h95Var.setText(pf6.e0(((t87) ((ArrayList) uj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pd9 pd9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, pd9 pd9Var) {
        boolean z;
        boolean z2;
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) uj4Var.r.get((String) arrayList.get(i));
            int i4 = pd9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        kka kkaVar = (kka) view;
                        t87 t87Var = (t87) arrayList2.get(i2);
                        if (kkaVar.getMessage() != null && kkaVar.getMessage().e1() == t87Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                            z3 = true;
                        }
                        kkaVar.f(t87Var, z3);
                        kkaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, kkaVar, t87Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                oka okaVar = (oka) view;
                t87 t87Var2 = (t87) arrayList2.get(i2);
                if (okaVar.getMessage() != null && okaVar.getMessage().e1() == t87Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                    z = true;
                }
                okaVar.c(t87Var2, z);
                okaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, okaVar, t87Var2, z3, (byte) 2));
                return;
            }
            ((h95) view).setText(pf6.e0(((t87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout h95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new oj4(this, context);
                } else {
                    ln4 ln4Var = new ln4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        ln4Var.setViewType(3);
                    } else {
                        ln4Var.setViewType(4);
                    }
                    ln4Var.setIsSingleCell(true);
                    frameLayout = ln4Var;
                }
                return ny6.h(frameLayout, frameLayout, -1, -2);
            }
            h95Var = new oka(2, null, context);
        } else {
            h95Var = new h95(context, null);
        }
        frameLayout = h95Var;
        return ny6.h(frameLayout, frameLayout, -1, -2);
    }
}
