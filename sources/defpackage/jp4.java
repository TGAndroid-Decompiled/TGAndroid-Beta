package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class jp4 extends jo9 {
    public final Context r;
    public final byte s;
    public final op4 w;

    public jp4(op4 op4Var, Context context, int i) {
        this.w = op4Var;
        this.r = context;
        this.s = i;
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
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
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
            mh5 mh5Var = (mh5) view;
            mh5Var.setText(qo6.e0(((vh7) ((ArrayList) op4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pp9 pp9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        boolean z;
        boolean z2;
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) op4Var.r.get((String) arrayList.get(i));
            int i4 = pp9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        nxa nxaVar = (nxa) view;
                        vh7 vh7Var = (vh7) arrayList2.get(i2);
                        if (nxaVar.getMessage() != null && nxaVar.getMessage().i1() == vh7Var.i1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && op4Var.Q)) {
                            z3 = true;
                        }
                        nxaVar.f(vh7Var, z3);
                        nxaVar.getViewTreeObserver().addOnPreDrawListener(new x62(this, nxaVar, vh7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                rxa rxaVar = (rxa) view;
                vh7 vh7Var2 = (vh7) arrayList2.get(i2);
                if (rxaVar.getMessage() != null && rxaVar.getMessage().i1() == vh7Var2.i1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && op4Var.Q)) {
                    z = true;
                }
                rxaVar.c(vh7Var2, z);
                rxaVar.getViewTreeObserver().addOnPreDrawListener(new x62(this, rxaVar, vh7Var2, z3, (byte) 2));
                return;
            }
            ((mh5) view).setText(qo6.e0(((vh7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout mh5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ip4(this, context);
                } else {
                    it4 it4Var = new it4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        it4Var.setViewType(3);
                    } else {
                        it4Var.setViewType(4);
                    }
                    it4Var.setIsSingleCell(true);
                    frameLayout = it4Var;
                }
                return qz6.h(frameLayout, frameLayout, -1, -2);
            }
            mh5Var = new rxa(2, null, context);
        } else {
            mh5Var = new mh5(context, null);
        }
        frameLayout = mh5Var;
        return qz6.h(frameLayout, frameLayout, -1, -2);
    }
}
