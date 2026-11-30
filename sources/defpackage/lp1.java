package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class lp1 extends rw7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final y57 g;
    public final k59 h;
    public final y57 i;
    public final SparseIntArray j;
    public final int k;
    public final wkc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final cv1 p;

    public lp1(cv1 cv1Var, int i, SparseArray sparseArray, boolean z, List list, y57 y57Var, k59 k59Var, y57 y57Var2, SparseIntArray sparseIntArray, int i2, wkc wkcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = cv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = y57Var;
        this.h = k59Var;
        this.i = y57Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = wkcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(wkc wkcVar, Object obj) {
        wkcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(wkc wkcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            wkcVar.addView(view);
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
        Context context = wkcVar.getContext();
        cv1 cv1Var = this.p;
        av1 av1Var = cv1Var.Ca;
        i3 = ((e) cv1Var).currentAccount;
        w59 w59Var = new w59(context, av1Var, i3, this.g, reactionCount2, true);
        k59 k59Var = this.h;
        w59Var.d(k59Var.getSeenUsers());
        w59Var.H = new td1(this, (byte) 7);
        w59Var.F = new i01(this, this.i, (byte) 16);
        w59Var.E = new qm0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            w59Var.setPredictiveCount(this.o);
            k59Var.setSeenCallback(new gw(w59Var, (byte) 3));
        }
        wkcVar.addView(w59Var);
        sparseArray.put(i, w59Var);
        return w59Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
