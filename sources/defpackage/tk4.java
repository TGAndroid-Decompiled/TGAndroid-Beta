package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class tk4 extends yf9 {
    public final Context r;
    public final byte s;
    public final yk4 w;

    public tk4(yk4 yk4Var, Context context, int i) {
        this.w = yk4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) yk4Var.r.get(arrayList.get(i))).size();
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
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !yk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        if (view == null) {
            view = new ub5(this.r, null);
            view.setBackgroundColor(cyb.v0(null, cyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ub5 ub5Var = (ub5) view;
            ub5Var.setText(hi6.e0(((ab7) ((ArrayList) yk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, eh9 eh9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        boolean z;
        boolean z2;
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) yk4Var.r.get((String) arrayList.get(i));
            int i4 = eh9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        eoa eoaVar = (eoa) view;
                        ab7 ab7Var = (ab7) arrayList2.get(i2);
                        if (eoaVar.getMessage() != null && eoaVar.getMessage().f1() == ab7Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && yk4Var.N)) {
                            z3 = true;
                        }
                        eoaVar.f(ab7Var, z3);
                        eoaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, eoaVar, ab7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                ioa ioaVar = (ioa) view;
                ab7 ab7Var2 = (ab7) arrayList2.get(i2);
                if (ioaVar.getMessage() != null && ioaVar.getMessage().f1() == ab7Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && yk4Var.N)) {
                    z = true;
                }
                ioaVar.c(ab7Var2, z);
                ioaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, ioaVar, ab7Var2, z3, (byte) 2));
                return;
            }
            ((ub5) view).setText(hi6.e0(((ab7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout ub5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new sk4(this, context);
                } else {
                    qo4 qo4Var = new qo4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        qo4Var.setViewType(3);
                    } else {
                        qo4Var.setViewType(4);
                    }
                    qo4Var.setIsSingleCell(true);
                    frameLayout = qo4Var;
                }
                return d37.h(frameLayout, frameLayout, -1, -2);
            }
            ub5Var = new ioa(2, null, context);
        } else {
            ub5Var = new ub5(context, null);
        }
        frameLayout = ub5Var;
        return d37.h(frameLayout, frameLayout, -1, -2);
    }
}
