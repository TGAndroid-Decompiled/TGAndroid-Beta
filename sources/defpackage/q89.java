package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class q89 {
    public final l99 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public q89(l99 l99Var, boolean z) {
        this.a = l99Var;
        this.e = z;
        l99Var.setItemsEnterAnimator(this);
    }

    public final void a() {
        ArrayList arrayList = this.g;
        int i = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                ((AnimatorSet) arrayList2.get(i2)).end();
                ((AnimatorSet) arrayList2.get(i2)).cancel();
            }
        }
        arrayList.clear();
        while (true) {
            ArrayList arrayList3 = this.h;
            int size = arrayList3.size();
            l99 l99Var = this.a;
            if (i < size) {
                l99Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                l99Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        l99 l99Var = this.a;
        int childCount = l99Var.getChildCount();
        pl4 pl4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = l99Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof pl4)) {
                pl4Var = childAt;
            }
        }
        y99 layoutManager = l99Var.getLayoutManager();
        if (pl4Var != null && layoutManager != null) {
            l99Var.removeView(pl4Var);
            this.c.add(pl4Var);
            l99Var.addView(pl4Var);
            layoutManager.L(pl4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(pl4Var, View.ALPHA, pl4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new xf8(this, pl4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        w32 w32Var = new w32(this, pl4Var, i, (byte) 3);
        this.h.add(w32Var);
        l99Var.getViewTreeObserver().addOnPreDrawListener(w32Var);
    }
}
