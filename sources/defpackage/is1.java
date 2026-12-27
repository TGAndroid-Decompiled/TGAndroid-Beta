package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class is1 extends ib8 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final vh7 g;
    public final rk9 h;
    public final vh7 i;
    public final SparseIntArray j;
    public final int k;
    public final poe l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final rx1 p;

    public is1(rx1 rx1Var, int i, SparseArray sparseArray, boolean z, List list, vh7 vh7Var, rk9 rk9Var, vh7 vh7Var2, SparseIntArray sparseIntArray, int i2, poe poeVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = rx1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = vh7Var;
        this.h = rk9Var;
        this.i = vh7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = poeVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(poe poeVar, Object obj) {
        poeVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(poe poeVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            poeVar.addView(view);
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
        Context context = poeVar.getContext();
        rx1 rx1Var = this.p;
        px1 px1Var = rx1Var.Na;
        i3 = ((e) rx1Var).currentAccount;
        dl9 dl9Var = new dl9(context, px1Var, i3, this.g, reactionCount2, true);
        rk9 rk9Var = this.h;
        dl9Var.d(rk9Var.getSeenUsers());
        dl9Var.K = new ue1(this, (byte) 8);
        dl9Var.I = new a31(this, this.i, (byte) 16);
        dl9Var.H = new mp0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            dl9Var.setPredictiveCount(this.o);
            rk9Var.setSeenCallback(new ey(dl9Var, (byte) 3));
        }
        poeVar.addView(dl9Var);
        sparseArray.put(i, dl9Var);
        return dl9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
