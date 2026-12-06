package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class bk4 extends xd9 {
    public final Context r;
    public final byte s;
    public final gk4 w;

    public bk4(gk4 gk4Var, Context context, int i) {
        this.w = gk4Var;
        this.r = context;
        this.s = i;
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
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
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
            w95 w95Var = (w95) view;
            w95Var.setText(fg6.e0(((k97) ((ArrayList) gk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ef9 ef9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, ef9 ef9Var) {
        boolean z;
        boolean z2;
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) gk4Var.r.get((String) arrayList.get(i));
            int i4 = ef9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        cma cmaVar = (cma) view;
                        k97 k97Var = (k97) arrayList2.get(i2);
                        if (cmaVar.getMessage() != null && cmaVar.getMessage().f1() == k97Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && gk4Var.N)) {
                            z3 = true;
                        }
                        cmaVar.f(k97Var, z3);
                        cmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, cmaVar, k97Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                hma hmaVar = (hma) view;
                k97 k97Var2 = (k97) arrayList2.get(i2);
                if (hmaVar.getMessage() != null && hmaVar.getMessage().f1() == k97Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && gk4Var.N)) {
                    z = true;
                }
                hmaVar.c(k97Var2, z);
                hmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, hmaVar, k97Var2, z3, (byte) 2));
                return;
            }
            ((w95) view).setText(fg6.e0(((k97) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout w95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ak4(this, context);
                } else {
                    wn4 wn4Var = new wn4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        wn4Var.setViewType(3);
                    } else {
                        wn4Var.setViewType(4);
                    }
                    wn4Var.setIsSingleCell(true);
                    frameLayout = wn4Var;
                }
                return ez6.h(frameLayout, frameLayout, -1, -2);
            }
            w95Var = new hma(2, null, context);
        } else {
            w95Var = new w95(context, null);
        }
        frameLayout = w95Var;
        return ez6.h(frameLayout, frameLayout, -1, -2);
    }
}
