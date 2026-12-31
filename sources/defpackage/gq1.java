package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class gq1 extends y08 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final z77 g;
    public final b89 h;
    public final z77 i;
    public final SparseIntArray j;
    public final int k;
    public final erf l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final wu1 p;

    public gq1(wu1 wu1Var, int i, SparseArray sparseArray, boolean z, List list, z77 z77Var, b89 b89Var, z77 z77Var2, SparseIntArray sparseIntArray, int i2, erf erfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = wu1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = z77Var;
        this.h = b89Var;
        this.i = z77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = erfVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(erf erfVar, int i) {
        int i2;
        rqc rqcVar;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            erfVar.addView(view);
            return view;
        }
        if (this.e) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        if (i2 >= 0) {
            rqcVar = (rqc) this.f.get(i2);
        } else {
            rqcVar = null;
        }
        rqc rqcVar2 = rqcVar;
        Context context = erfVar.getContext();
        wu1 wu1Var = this.p;
        uu1 uu1Var = wu1Var.Na;
        i3 = ((e) wu1Var).currentAccount;
        k89 k89Var = new k89(context, uu1Var, i3, this.g, rqcVar2, true);
        b89 b89Var = this.h;
        k89Var.d(b89Var.getSeenUsers());
        k89Var.K = new xc1(this, (byte) 8);
        k89Var.I = new o11(this, this.i, (byte) 16);
        k89Var.H = new ko0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            k89Var.setPredictiveCount(this.o);
            b89Var.setSeenCallback(new lx(k89Var, (byte) 3));
        }
        erfVar.addView(k89Var);
        sparseArray.put(i, k89Var);
        return k89Var;
    }
}
