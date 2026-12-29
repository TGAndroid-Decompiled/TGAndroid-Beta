package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class rl4 extends xg9 {
    public final Context r;
    public final byte s;
    public final vl4 w;

    public rl4(vl4 vl4Var, Context context, int i) {
        this.w = vl4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) vl4Var.r.get(arrayList.get(i))).size();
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
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vl4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        if (view == null) {
            view = new kd5(this.r, null);
            view.setBackgroundColor(yle.v0(null, yle.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            kd5 kd5Var = (kd5) view;
            kd5Var.setText(fj6.e0(((dc7) ((ArrayList) vl4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ci9 ci9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, ci9 ci9Var) {
        boolean z;
        boolean z2;
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vl4Var.r.get((String) arrayList.get(i));
            int i4 = ci9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        yoa yoaVar = (yoa) view;
                        dc7 dc7Var = (dc7) arrayList2.get(i2);
                        if (yoaVar.getMessage() != null && yoaVar.getMessage().j1() == dc7Var.j1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vl4Var.Q)) {
                            z3 = true;
                        }
                        yoaVar.f(dc7Var, z3);
                        yoaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, yoaVar, dc7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                cpa cpaVar = (cpa) view;
                dc7 dc7Var2 = (dc7) arrayList2.get(i2);
                if (cpaVar.getMessage() != null && cpaVar.getMessage().j1() == dc7Var2.j1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vl4Var.Q)) {
                    z = true;
                }
                cpaVar.c(dc7Var2, z);
                cpaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, cpaVar, dc7Var2, z3, (byte) 2));
                return;
            }
            ((kd5) view).setText(fj6.e0(((dc7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout kd5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ql4(this, context);
                } else {
                    lp4 lp4Var = new lp4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        lp4Var.setViewType(3);
                    } else {
                        lp4Var.setViewType(4);
                    }
                    lp4Var.setIsSingleCell(true);
                    frameLayout = lp4Var;
                }
                return zt6.i(frameLayout, frameLayout, -1, -2);
            }
            kd5Var = new cpa(2, null, context);
        } else {
            kd5Var = new kd5(context, null);
        }
        frameLayout = kd5Var;
        return zt6.i(frameLayout, frameLayout, -1, -2);
    }
}
