package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class uk4 extends bg9 {
    public final Context r;
    public final byte s;
    public final zk4 w;

    public uk4(zk4 zk4Var, Context context, int i) {
        this.w = zk4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) zk4Var.r.get(arrayList.get(i))).size();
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
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        if (view == null) {
            view = new yb5(this.r, null);
            view.setBackgroundColor(gyb.v0(null, gyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            yb5 yb5Var = (yb5) view;
            yb5Var.setText(ki6.e0(((db7) ((ArrayList) zk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, hh9 hh9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, hh9 hh9Var) {
        boolean z;
        boolean z2;
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zk4Var.r.get((String) arrayList.get(i));
            int i4 = hh9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        hoa hoaVar = (hoa) view;
                        db7 db7Var = (db7) arrayList2.get(i2);
                        if (hoaVar.getMessage() != null && hoaVar.getMessage().f1() == db7Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                            z3 = true;
                        }
                        hoaVar.f(db7Var, z3);
                        hoaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, hoaVar, db7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                loa loaVar = (loa) view;
                db7 db7Var2 = (db7) arrayList2.get(i2);
                if (loaVar.getMessage() != null && loaVar.getMessage().f1() == db7Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                    z = true;
                }
                loaVar.c(db7Var2, z);
                loaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, loaVar, db7Var2, z3, (byte) 2));
                return;
            }
            ((yb5) view).setText(ki6.e0(((db7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout yb5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new tk4(this, context);
                } else {
                    ro4 ro4Var = new ro4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        ro4Var.setViewType(3);
                    } else {
                        ro4Var.setViewType(4);
                    }
                    ro4Var.setIsSingleCell(true);
                    frameLayout = ro4Var;
                }
                return g37.h(frameLayout, frameLayout, -1, -2);
            }
            yb5Var = new loa(2, null, context);
        } else {
            yb5Var = new yb5(context, null);
        }
        frameLayout = yb5Var;
        return g37.h(frameLayout, frameLayout, -1, -2);
    }
}
