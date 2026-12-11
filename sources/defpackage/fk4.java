package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class fk4 extends te9 {
    public final Context r;
    public final byte s;
    public final kk4 w;

    public fk4(kk4 kk4Var, Context context, int i) {
        this.w = kk4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) kk4Var.r.get(arrayList.get(i))).size();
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
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !kk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (view == null) {
            view = new ab5(this.r, null);
            view.setBackgroundColor(jwb.x0(null, jwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ab5 ab5Var = (ab5) view;
            ab5Var.setText(jh6.e0(((ca7) ((ArrayList) kk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, zf9 zf9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, zf9 zf9Var) {
        boolean z;
        boolean z2;
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = zf9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        rma rmaVar = (rma) view;
                        ca7 ca7Var = (ca7) arrayList2.get(i2);
                        if (rmaVar.getMessage() != null && rmaVar.getMessage().f1() == ca7Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                            z3 = true;
                        }
                        rmaVar.f(ca7Var, z3);
                        rmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, rmaVar, ca7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                wma wmaVar = (wma) view;
                ca7 ca7Var2 = (ca7) arrayList2.get(i2);
                if (wmaVar.getMessage() != null && wmaVar.getMessage().f1() == ca7Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                    z = true;
                }
                wmaVar.c(ca7Var2, z);
                wmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, wmaVar, ca7Var2, z3, (byte) 2));
                return;
            }
            ((ab5) view).setText(jh6.e0(((ca7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout ab5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ek4(this, context);
                } else {
                    ao4 ao4Var = new ao4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        ao4Var.setViewType(3);
                    } else {
                        ao4Var.setViewType(4);
                    }
                    ao4Var.setIsSingleCell(true);
                    frameLayout = ao4Var;
                }
                return xz6.h(frameLayout, frameLayout, -1, -2);
            }
            ab5Var = new wma(2, null, context);
        } else {
            ab5Var = new ab5(context, null);
        }
        frameLayout = ab5Var;
        return xz6.h(frameLayout, frameLayout, -1, -2);
    }
}
