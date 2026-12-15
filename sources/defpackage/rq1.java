package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class rq1 extends c38 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final xa7 g;
    public final ac9 h;
    public final xa7 i;
    public final SparseIntArray j;
    public final int k;
    public final fsc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, xa7 xa7Var, ac9 ac9Var, xa7 xa7Var2, SparseIntArray sparseIntArray, int i2, fsc fscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = xa7Var;
        this.h = ac9Var;
        this.i = xa7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = fscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(fsc fscVar, Object obj) {
        fscVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(fsc fscVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            fscVar.addView(view);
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
        Context context = fscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i3 = ((e) gw1Var).currentAccount;
        nc9 nc9Var = new nc9(context, ew1Var, i3, this.g, reactionCount2, true);
        ac9 ac9Var = this.h;
        nc9Var.d(ac9Var.getSeenUsers());
        nc9Var.H = new ff1(this, (byte) 6);
        nc9Var.F = new q11(this, this.i, (byte) 16);
        nc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            nc9Var.setPredictiveCount(this.o);
            ac9Var.setSeenCallback(new dx(nc9Var, (byte) 3));
        }
        fscVar.addView(nc9Var);
        sparseArray.put(i, nc9Var);
        return nc9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
