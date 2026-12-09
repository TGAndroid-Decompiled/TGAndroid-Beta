package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class vq1 extends m28 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final pa7 g;
    public final ib9 h;
    public final pa7 i;
    public final SparseIntArray j;
    public final int k;
    public final wqc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final kw1 p;

    public vq1(kw1 kw1Var, int i, SparseArray sparseArray, boolean z, List list, pa7 pa7Var, ib9 ib9Var, pa7 pa7Var2, SparseIntArray sparseIntArray, int i2, wqc wqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = kw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = pa7Var;
        this.h = ib9Var;
        this.i = pa7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = wqcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(wqc wqcVar, Object obj) {
        wqcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(wqc wqcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            wqcVar.addView(view);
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
        Context context = wqcVar.getContext();
        kw1 kw1Var = this.p;
        iw1 iw1Var = kw1Var.Da;
        i3 = ((e) kw1Var).currentAccount;
        vb9 vb9Var = new vb9(context, iw1Var, i3, this.g, reactionCount2, true);
        ib9 ib9Var = this.h;
        vb9Var.d(ib9Var.getSeenUsers());
        vb9Var.H = new cf1(this, (byte) 7);
        vb9Var.F = new q11(this, this.i, (byte) 16);
        vb9Var.E = new yn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            vb9Var.setPredictiveCount(this.o);
            ib9Var.setSeenCallback(new dx(vb9Var, (byte) 3));
        }
        wqcVar.addView(vb9Var);
        sparseArray.put(i, vb9Var);
        return vb9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
