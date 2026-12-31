package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class dj4 extends mb9 {
    public final Context r;
    public final byte s;
    public final hj4 w;

    public dj4(hj4 hj4Var, Context context, int i) {
        this.w = hj4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) hj4Var.r.get(arrayList.get(i))).size();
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
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !hj4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        if (view == null) {
            view = new qa5(this.r, null);
            view.setBackgroundColor(ave.v0(null, ave.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            qa5 qa5Var = (qa5) view;
            qa5Var.setText(rf6.e0(((z77) ((ArrayList) hj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, rc9 rc9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, rc9 rc9Var) {
        boolean z;
        boolean z2;
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) hj4Var.r.get((String) arrayList.get(i));
            int i4 = rc9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        mia miaVar = (mia) view;
                        z77 z77Var = (z77) arrayList2.get(i2);
                        if (miaVar.getMessage() != null && miaVar.getMessage().j1() == z77Var.j1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && hj4Var.Q)) {
                            z3 = true;
                        }
                        miaVar.f(z77Var, z3);
                        miaVar.getViewTreeObserver().addOnPreDrawListener(new w32(this, miaVar, z77Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                qia qiaVar = (qia) view;
                z77 z77Var2 = (z77) arrayList2.get(i2);
                if (qiaVar.getMessage() != null && qiaVar.getMessage().j1() == z77Var2.j1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && hj4Var.Q)) {
                    z = true;
                }
                qiaVar.c(z77Var2, z);
                qiaVar.getViewTreeObserver().addOnPreDrawListener(new w32(this, qiaVar, z77Var2, z3, (byte) 2));
                return;
            }
            ((qa5) view).setText(rf6.e0(((z77) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout qa5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new cj4(this, context);
                } else {
                    zm4 zm4Var = new zm4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        zm4Var.setViewType(3);
                    } else {
                        zm4Var.setViewType(4);
                    }
                    zm4Var.setIsSingleCell(true);
                    frameLayout = zm4Var;
                }
                return zo6.j(frameLayout, frameLayout, -1, -2);
            }
            qa5Var = new qia(2, null, context);
        } else {
            qa5Var = new qa5(context, null);
        }
        frameLayout = qa5Var;
        return zo6.j(frameLayout, frameLayout, -1, -2);
    }
}
