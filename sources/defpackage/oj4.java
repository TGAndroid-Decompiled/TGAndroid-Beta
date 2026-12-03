package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class oj4 extends gc9 {
    public final Context r;
    public final byte s;
    public final tj4 w;

    public oj4(tj4 tj4Var, Context context, int i) {
        this.w = tj4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) tj4Var.r.get(arrayList.get(i))).size();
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
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !tj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        if (view == null) {
            view = new g95(this.r, null);
            view.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            g95 g95Var = (g95) view;
            g95Var.setText(of6.e0(((s87) ((ArrayList) tj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, od9 od9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, od9 od9Var) {
        boolean z;
        boolean z2;
        tj4 tj4Var = this.w;
        ArrayList arrayList = tj4Var.n;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) tj4Var.r.get((String) arrayList.get(i));
            int i4 = od9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        jka jkaVar = (jka) view;
                        s87 s87Var = (s87) arrayList2.get(i2);
                        if (jkaVar.getMessage() != null && jkaVar.getMessage().e1() == s87Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && tj4Var.N)) {
                            z3 = true;
                        }
                        jkaVar.f(s87Var, z3);
                        jkaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, jkaVar, s87Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                nka nkaVar = (nka) view;
                s87 s87Var2 = (s87) arrayList2.get(i2);
                if (nkaVar.getMessage() != null && nkaVar.getMessage().e1() == s87Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && tj4Var.N)) {
                    z = true;
                }
                nkaVar.c(s87Var2, z);
                nkaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, nkaVar, s87Var2, z3, (byte) 2));
                return;
            }
            ((g95) view).setText(of6.e0(((s87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout g95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new nj4(this, context);
                } else {
                    kn4 kn4Var = new kn4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        kn4Var.setViewType(3);
                    } else {
                        kn4Var.setViewType(4);
                    }
                    kn4Var.setIsSingleCell(true);
                    frameLayout = kn4Var;
                }
                return my6.h(frameLayout, frameLayout, -1, -2);
            }
            g95Var = new nka(2, null, context);
        } else {
            g95Var = new g95(context, null);
        }
        frameLayout = g95Var;
        return my6.h(frameLayout, frameLayout, -1, -2);
    }
}
