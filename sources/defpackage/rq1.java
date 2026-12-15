package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class rq1 extends g38 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final ab7 g;
    public final dc9 h;
    public final ab7 i;
    public final SparseIntArray j;
    public final int k;
    public final nsc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, ab7 ab7Var, dc9 dc9Var, ab7 ab7Var2, SparseIntArray sparseIntArray, int i2, nsc nscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = ab7Var;
        this.h = dc9Var;
        this.i = ab7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = nscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(nsc nscVar, Object obj) {
        nscVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(nsc nscVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            nscVar.addView(view);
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
        Context context = nscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i3 = ((e) gw1Var).currentAccount;
        qc9 qc9Var = new qc9(context, ew1Var, i3, this.g, reactionCount2, true);
        dc9 dc9Var = this.h;
        qc9Var.d(dc9Var.getSeenUsers());
        qc9Var.H = new ff1(this, (byte) 6);
        qc9Var.F = new q11(this, this.i, (byte) 16);
        qc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            qc9Var.setPredictiveCount(this.o);
            dc9Var.setSeenCallback(new dx(qc9Var, (byte) 3));
        }
        nscVar.addView(qc9Var);
        sparseArray.put(i, qc9Var);
        return qc9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
