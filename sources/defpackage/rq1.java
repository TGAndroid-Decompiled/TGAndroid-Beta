package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class rq1 extends k38 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final db7 g;
    public final gc9 h;
    public final db7 i;
    public final SparseIntArray j;
    public final int k;
    public final rsc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, db7 db7Var, gc9 gc9Var, db7 db7Var2, SparseIntArray sparseIntArray, int i2, rsc rscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = db7Var;
        this.h = gc9Var;
        this.i = db7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = rscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(rsc rscVar, Object obj) {
        rscVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(rsc rscVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            rscVar.addView(view);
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
        Context context = rscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i3 = ((e) gw1Var).currentAccount;
        tc9 tc9Var = new tc9(context, ew1Var, i3, this.g, reactionCount2, true);
        gc9 gc9Var = this.h;
        tc9Var.d(gc9Var.getSeenUsers());
        tc9Var.H = new ff1(this, (byte) 6);
        tc9Var.F = new q11(this, this.i, (byte) 16);
        tc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            tc9Var.setPredictiveCount(this.o);
            gc9Var.setSeenCallback(new dx(tc9Var, (byte) 3));
        }
        rscVar.addView(tc9Var);
        sparseArray.put(i, tc9Var);
        return tc9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
