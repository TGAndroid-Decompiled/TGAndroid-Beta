package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qq1 extends h18 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final k97 g;
    public final da9 h;
    public final k97 i;
    public final SparseIntArray j;
    public final int k;
    public final cqc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final gw1 p;

    public qq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, k97 k97Var, da9 da9Var, k97 k97Var2, SparseIntArray sparseIntArray, int i2, cqc cqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = k97Var;
        this.h = da9Var;
        this.i = k97Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = cqcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(cqc cqcVar, Object obj) {
        cqcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(cqc cqcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            cqcVar.addView(view);
            return view;
        }
        if (this.e) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        if (i2 >= 0) {
            reactionCount = (TLRPC.ReactionCount) this.f.get(i2);
        } else {
            reactionCount = null;
        }
        TLRPC.ReactionCount reactionCount2 = reactionCount;
        Context context = cqcVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Da;
        i3 = ((e) gw1Var).currentAccount;
        pa9 pa9Var = new pa9(context, ew1Var, i3, this.g, reactionCount2, true);
        da9 da9Var = this.h;
        pa9Var.d(da9Var.getSeenUsers());
        pa9Var.H = new gf1(this, (byte) 6);
        pa9Var.F = new l11(this, this.i, (byte) 16);
        pa9Var.E = new tn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            pa9Var.setPredictiveCount(this.o);
            da9Var.setSeenCallback(new yw(pa9Var, (byte) 3));
        }
        cqcVar.addView(pa9Var);
        sparseArray.put(i, pa9Var);
        return pa9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
