package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class or1 extends x98 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final ug7 g;
    public final cj9 h;
    public final ug7 i;
    public final SparseIntArray j;
    public final int k;
    public final z2d l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final zw1 p;

    public or1(zw1 zw1Var, int i, SparseArray sparseArray, boolean z, List list, ug7 ug7Var, cj9 cj9Var, ug7 ug7Var2, SparseIntArray sparseIntArray, int i2, z2d z2dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = zw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = ug7Var;
        this.h = cj9Var;
        this.i = ug7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = z2dVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(z2d z2dVar, Object obj) {
        z2dVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(z2d z2dVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            z2dVar.addView(view);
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
        Context context = z2dVar.getContext();
        zw1 zw1Var = this.p;
        xw1 xw1Var = zw1Var.Ka;
        i3 = ((e) zw1Var).currentAccount;
        pj9 pj9Var = new pj9(context, xw1Var, i3, this.g, reactionCount2, true);
        cj9 cj9Var = this.h;
        pj9Var.d(cj9Var.getSeenUsers());
        pj9Var.K = new wf1(this, (byte) 6);
        pj9Var.I = new g21(this, this.i, (byte) 16);
        pj9Var.H = new qo0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            pj9Var.setPredictiveCount(this.o);
            cj9Var.setSeenCallback(new fx(pj9Var, (byte) 3));
        }
        z2dVar.addView(pj9Var);
        sparseArray.put(i, pj9Var);
        return pj9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
