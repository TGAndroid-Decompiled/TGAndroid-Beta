package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class ms1 extends na8 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final qh7 g;
    public final wj9 h;
    public final qh7 i;
    public final SparseIntArray j;
    public final int k;
    public final y3d l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final wx1 p;

    public ms1(wx1 wx1Var, int i, SparseArray sparseArray, boolean z, List list, qh7 qh7Var, wj9 wj9Var, qh7 qh7Var2, SparseIntArray sparseIntArray, int i2, y3d y3dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = wx1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = qh7Var;
        this.h = wj9Var;
        this.i = qh7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = y3dVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(y3d y3dVar, Object obj) {
        y3dVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(y3d y3dVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            y3dVar.addView(view);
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
        Context context = y3dVar.getContext();
        wx1 wx1Var = this.p;
        ux1 ux1Var = wx1Var.Ma;
        i3 = ((e) wx1Var).currentAccount;
        jk9 jk9Var = new jk9(context, ux1Var, i3, this.g, reactionCount2, true);
        wj9 wj9Var = this.h;
        jk9Var.d(wj9Var.getSeenUsers());
        jk9Var.K = new ye1(this, (byte) 8);
        jk9Var.I = new e31(this, this.i, (byte) 16);
        jk9Var.H = new pp0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            jk9Var.setPredictiveCount(this.o);
            wj9Var.setSeenCallback(new gy(jk9Var, (byte) 3));
        }
        y3dVar.addView(jk9Var);
        sparseArray.put(i, jk9Var);
        return jk9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
