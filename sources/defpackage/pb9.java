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
public final class pb9 {
    public final lc9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public pb9(lc9 lc9Var, boolean z) {
        this.a = lc9Var;
        this.e = z;
        lc9Var.setItemsEnterAnimator(this);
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
            lc9 lc9Var = this.a;
            if (i < size) {
                lc9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                lc9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        lc9 lc9Var = this.a;
        int childCount = lc9Var.getChildCount();
        kn4 kn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = lc9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof kn4)) {
                kn4Var = childAt;
            }
        }
        zc9 layoutManager = lc9Var.getLayoutManager();
        if (kn4Var != null && layoutManager != null) {
            lc9Var.removeView(kn4Var);
            this.c.add(kn4Var);
            lc9Var.addView(kn4Var);
            layoutManager.L(kn4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(kn4Var, View.ALPHA, kn4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new zi8(this, kn4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        z42 z42Var = new z42(this, kn4Var, i, (byte) 3);
        this.h.add(z42Var);
        lc9Var.getViewTreeObserver().addOnPreDrawListener(z42Var);
    }
}
