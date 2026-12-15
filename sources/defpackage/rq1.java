package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class rq1 extends h38 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final bb7 g;
    public final ec9 h;
    public final bb7 i;
    public final SparseIntArray j;
    public final int k;
    public final psc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, bb7 bb7Var, ec9 ec9Var, bb7 bb7Var2, SparseIntArray sparseIntArray, int i2, psc pscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = bb7Var;
        this.h = ec9Var;
        this.i = bb7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = pscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(psc pscVar, Object obj) {
        pscVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(psc pscVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            pscVar.addView(view);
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
        Context context = pscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i3 = ((e) gw1Var).currentAccount;
        rc9 rc9Var = new rc9(context, ew1Var, i3, this.g, reactionCount2, true);
        ec9 ec9Var = this.h;
        rc9Var.d(ec9Var.getSeenUsers());
        rc9Var.H = new ff1(this, (byte) 6);
        rc9Var.F = new q11(this, this.i, (byte) 16);
        rc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            rc9Var.setPredictiveCount(this.o);
            ec9Var.setSeenCallback(new dx(rc9Var, (byte) 3));
        }
        pscVar.addView(rc9Var);
        sparseArray.put(i, rc9Var);
        return rc9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
