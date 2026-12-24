package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qq1 extends y48 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final fc7 g;
    public final ce9 h;
    public final fc7 i;
    public final SparseIntArray j;
    public final int k;
    public final yvc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final zv1 p;

    public qq1(zv1 zv1Var, int i, SparseArray sparseArray, boolean z, List list, fc7 fc7Var, ce9 ce9Var, fc7 fc7Var2, SparseIntArray sparseIntArray, int i2, yvc yvcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = zv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = fc7Var;
        this.h = ce9Var;
        this.i = fc7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = yvcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(yvc yvcVar, Object obj) {
        yvcVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(yvc yvcVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            yvcVar.addView(view);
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
        Context context = yvcVar.getContext();
        zv1 zv1Var = this.p;
        xv1 xv1Var = zv1Var.Ia;
        i3 = ((e) zv1Var).currentAccount;
        pe9 pe9Var = new pe9(context, xv1Var, i3, this.g, reactionCount2, true);
        ce9 ce9Var = this.h;
        pe9Var.d(ce9Var.getSeenUsers());
        pe9Var.H = new bf1(this, (byte) 6);
        pe9Var.F = new n11(this, this.i, (byte) 16);
        pe9Var.E = new xn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            pe9Var.setPredictiveCount(this.o);
            ce9Var.setSeenCallback(new dx(pe9Var, (byte) 3));
        }
        yvcVar.addView(pe9Var);
        sparseArray.put(i, pe9Var);
        return pe9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
