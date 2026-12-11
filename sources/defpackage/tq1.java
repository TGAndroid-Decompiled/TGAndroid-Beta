package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class tq1 extends b28 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final ca7 g;
    public final za9 h;
    public final ca7 i;
    public final SparseIntArray j;
    public final int k;
    public final mqc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final hw1 p;

    public tq1(hw1 hw1Var, int i, SparseArray sparseArray, boolean z, List list, ca7 ca7Var, za9 za9Var, ca7 ca7Var2, SparseIntArray sparseIntArray, int i2, mqc mqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = hw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = ca7Var;
        this.h = za9Var;
        this.i = ca7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = mqcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(mqc mqcVar, Object obj) {
        mqcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(mqc mqcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            mqcVar.addView(view);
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
        Context context = mqcVar.getContext();
        hw1 hw1Var = this.p;
        fw1 fw1Var = hw1Var.Ha;
        i3 = ((e) hw1Var).currentAccount;
        mb9 mb9Var = new mb9(context, fw1Var, i3, this.g, reactionCount2, true);
        za9 za9Var = this.h;
        mb9Var.d(za9Var.getSeenUsers());
        mb9Var.H = new bf1(this, (byte) 7);
        mb9Var.F = new q11(this, this.i, (byte) 16);
        mb9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            mb9Var.setPredictiveCount(this.o);
            za9Var.setSeenCallback(new cx(mb9Var, (byte) 3));
        }
        mqcVar.addView(mb9Var);
        sparseArray.put(i, mb9Var);
        return mb9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
