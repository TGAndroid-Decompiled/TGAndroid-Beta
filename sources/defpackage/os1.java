package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class os1 extends mb8 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final fi7 g;
    public final xk9 h;
    public final fi7 i;
    public final SparseIntArray j;
    public final int k;
    public final j5d l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final yx1 p;

    public os1(yx1 yx1Var, int i, SparseArray sparseArray, boolean z, List list, fi7 fi7Var, xk9 xk9Var, fi7 fi7Var2, SparseIntArray sparseIntArray, int i2, j5d j5dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = yx1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = fi7Var;
        this.h = xk9Var;
        this.i = fi7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = j5dVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(j5d j5dVar, Object obj) {
        j5dVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(j5d j5dVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            j5dVar.addView(view);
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
        Context context = j5dVar.getContext();
        yx1 yx1Var = this.p;
        wx1 wx1Var = yx1Var.Ma;
        i3 = ((e) yx1Var).currentAccount;
        jl9 jl9Var = new jl9(context, wx1Var, i3, this.g, reactionCount2, true);
        xk9 xk9Var = this.h;
        jl9Var.d(xk9Var.getSeenUsers());
        jl9Var.K = new af1(this, (byte) 8);
        jl9Var.I = new g31(this, this.i, (byte) 16);
        jl9Var.H = new qp0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            jl9Var.setPredictiveCount(this.o);
            xk9Var.setSeenCallback(new gy(jl9Var, (byte) 3));
        }
        j5dVar.addView(jl9Var);
        sparseArray.put(i, jl9Var);
        return jl9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
