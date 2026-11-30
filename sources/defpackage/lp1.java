package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class lp1 extends yx7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final a77 g;
    public final q69 h;
    public final a77 i;
    public final SparseIntArray j;
    public final int k;
    public final emc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final cv1 p;

    public lp1(cv1 cv1Var, int i, SparseArray sparseArray, boolean z, List list, a77 a77Var, q69 q69Var, a77 a77Var2, SparseIntArray sparseIntArray, int i2, emc emcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = cv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = a77Var;
        this.h = q69Var;
        this.i = a77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = emcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(emc emcVar, Object obj) {
        emcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(emc emcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            emcVar.addView(view);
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
        Context context = emcVar.getContext();
        cv1 cv1Var = this.p;
        av1 av1Var = cv1Var.Da;
        i3 = ((e) cv1Var).currentAccount;
        c79 c79Var = new c79(context, av1Var, i3, this.g, reactionCount2, true);
        q69 q69Var = this.h;
        c79Var.d(q69Var.getSeenUsers());
        c79Var.H = new ce1(this, (byte) 6);
        c79Var.F = new i01(this, this.i, (byte) 16);
        c79Var.E = new qm0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            c79Var.setPredictiveCount(this.o);
            q69Var.setSeenCallback(new gw(c79Var, (byte) 3));
        }
        emcVar.addView(c79Var);
        sparseArray.put(i, c79Var);
        return c79Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
