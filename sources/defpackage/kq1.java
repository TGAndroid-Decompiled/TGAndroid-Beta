package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class kq1 extends sz7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final s87 g;
    public final k89 h;
    public final s87 i;
    public final SparseIntArray j;
    public final int k;
    public final foc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final bw1 p;

    public kq1(bw1 bw1Var, int i, SparseArray sparseArray, boolean z, List list, s87 s87Var, k89 k89Var, s87 s87Var2, SparseIntArray sparseIntArray, int i2, foc focVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = bw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = s87Var;
        this.h = k89Var;
        this.i = s87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = focVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(foc focVar, Object obj) {
        focVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(foc focVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            focVar.addView(view);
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
        Context context = focVar.getContext();
        bw1 bw1Var = this.p;
        zv1 zv1Var = bw1Var.Da;
        i3 = ((e) bw1Var).currentAccount;
        x89 x89Var = new x89(context, zv1Var, i3, this.g, reactionCount2, true);
        k89 k89Var = this.h;
        x89Var.d(k89Var.getSeenUsers());
        x89Var.H = new re1(this, (byte) 7);
        x89Var.F = new f11(this, this.i, (byte) 16);
        x89Var.E = new nn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            x89Var.setPredictiveCount(this.o);
            k89Var.setSeenCallback(new sw(x89Var, (byte) 3));
        }
        focVar.addView(x89Var);
        sparseArray.put(i, x89Var);
        return x89Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
