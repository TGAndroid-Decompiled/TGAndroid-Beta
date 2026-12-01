package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class vi4 extends ob9 {
    public final Context r;
    public final byte s;
    public final aj4 w;

    public vi4(aj4 aj4Var, Context context, int i) {
        this.w = aj4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) aj4Var.r.get(arrayList.get(i))).size();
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
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !aj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        if (view == null) {
            view = new n85(this.r, null);
            view.setBackgroundColor(ctb.w0(null, ctb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            n85 n85Var = (n85) view;
            n85Var.setText(ve6.e0(((a87) ((ArrayList) aj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, yc9 yc9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, yc9 yc9Var) {
        boolean z;
        boolean z2;
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) aj4Var.r.get((String) arrayList.get(i));
            int i4 = yc9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        tja tjaVar = (tja) view;
                        a87 a87Var = (a87) arrayList2.get(i2);
                        if (tjaVar.getMessage() != null && tjaVar.getMessage().e1() == a87Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && aj4Var.N)) {
                            z3 = true;
                        }
                        tjaVar.f(a87Var, z3);
                        tjaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, tjaVar, a87Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                xja xjaVar = (xja) view;
                a87 a87Var2 = (a87) arrayList2.get(i2);
                if (xjaVar.getMessage() != null && xjaVar.getMessage().e1() == a87Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && aj4Var.N)) {
                    z = true;
                }
                xjaVar.c(a87Var2, z);
                xjaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, xjaVar, a87Var2, z3, (byte) 2));
                return;
            }
            ((n85) view).setText(ve6.e0(((a87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout n85Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ui4(this, context);
                } else {
                    sm4 sm4Var = new sm4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        sm4Var.setViewType(3);
                    } else {
                        sm4Var.setViewType(4);
                    }
                    sm4Var.setIsSingleCell(true);
                    frameLayout = sm4Var;
                }
                return sw6.h(frameLayout, frameLayout, -1, -2);
            }
            n85Var = new xja(2, null, context);
        } else {
            n85Var = new n85(context, null);
        }
        frameLayout = n85Var;
        return sw6.h(frameLayout, frameLayout, -1, -2);
    }
}
