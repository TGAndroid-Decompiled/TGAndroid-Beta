package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class kq1 extends tz7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final t87 g;
    public final l89 h;
    public final t87 i;
    public final SparseIntArray j;
    public final int k;
    public final goc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final bw1 p;

    public kq1(bw1 bw1Var, int i, SparseArray sparseArray, boolean z, List list, t87 t87Var, l89 l89Var, t87 t87Var2, SparseIntArray sparseIntArray, int i2, goc gocVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = bw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = t87Var;
        this.h = l89Var;
        this.i = t87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = gocVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(goc gocVar, Object obj) {
        gocVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(goc gocVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            gocVar.addView(view);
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
        Context context = gocVar.getContext();
        bw1 bw1Var = this.p;
        zv1 zv1Var = bw1Var.Da;
        i3 = ((e) bw1Var).currentAccount;
        y89 y89Var = new y89(context, zv1Var, i3, this.g, reactionCount2, true);
        l89 l89Var = this.h;
        y89Var.d(l89Var.getSeenUsers());
        y89Var.H = new re1(this, (byte) 7);
        y89Var.F = new f11(this, this.i, (byte) 16);
        y89Var.E = new nn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            y89Var.setPredictiveCount(this.o);
            l89Var.setSeenCallback(new sw(y89Var, (byte) 3));
        }
        gocVar.addView(y89Var);
        sparseArray.put(i, y89Var);
        return y89Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
