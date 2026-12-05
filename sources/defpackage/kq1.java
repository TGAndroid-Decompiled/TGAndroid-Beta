package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class kq1 extends a18 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final e97 g;
    public final u99 h;
    public final e97 i;
    public final SparseIntArray j;
    public final int k;
    public final vpc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final bw1 p;

    public kq1(bw1 bw1Var, int i, SparseArray sparseArray, boolean z, List list, e97 e97Var, u99 u99Var, e97 e97Var2, SparseIntArray sparseIntArray, int i2, vpc vpcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = bw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = e97Var;
        this.h = u99Var;
        this.i = e97Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = vpcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(vpc vpcVar, Object obj) {
        vpcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(vpc vpcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            vpcVar.addView(view);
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
        Context context = vpcVar.getContext();
        bw1 bw1Var = this.p;
        zv1 zv1Var = bw1Var.Da;
        i3 = ((e) bw1Var).currentAccount;
        ga9 ga9Var = new ga9(context, zv1Var, i3, this.g, reactionCount2, true);
        u99 u99Var = this.h;
        ga9Var.d(u99Var.getSeenUsers());
        ga9Var.H = new se1(this, (byte) 7);
        ga9Var.F = new g11(this, this.i, (byte) 16);
        ga9Var.E = new on0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            ga9Var.setPredictiveCount(this.o);
            u99Var.setSeenCallback(new tw(ga9Var, (byte) 3));
        }
        vpcVar.addView(ga9Var);
        sparseArray.put(i, ga9Var);
        return ga9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
