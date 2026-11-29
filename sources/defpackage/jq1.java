package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class jq1 extends bx7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final s67 g;
    public final r59 h;
    public final s67 i;
    public final SparseIntArray j;
    public final int k;
    public final hlc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final zv1 p;

    public jq1(zv1 zv1Var, int i, SparseArray sparseArray, boolean z, List list, s67 s67Var, r59 r59Var, s67 s67Var2, SparseIntArray sparseIntArray, int i2, hlc hlcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = zv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = s67Var;
        this.h = r59Var;
        this.i = s67Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = hlcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(hlc hlcVar, Object obj) {
        hlcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(hlc hlcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            hlcVar.addView(view);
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
        Context context = hlcVar.getContext();
        zv1 zv1Var = this.p;
        xv1 xv1Var = zv1Var.Ca;
        i3 = ((e) zv1Var).currentAccount;
        e69 e69Var = new e69(context, xv1Var, i3, this.g, reactionCount2, true);
        r59 r59Var = this.h;
        e69Var.d(r59Var.getSeenUsers());
        e69Var.H = new yc1(this, (byte) 9);
        e69Var.F = new h11(this, this.i, (byte) 16);
        e69Var.E = new qn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            e69Var.setPredictiveCount(this.o);
            r59Var.setSeenCallback(new gx(e69Var, (byte) 3));
        }
        hlcVar.addView(e69Var);
        sparseArray.put(i, e69Var);
        return e69Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
