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
public final class qb9 {
    public final mc9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public qb9(mc9 mc9Var, boolean z) {
        this.a = mc9Var;
        this.e = z;
        mc9Var.setItemsEnterAnimator(this);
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
            mc9 mc9Var = this.a;
            if (i < size) {
                mc9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                mc9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        mc9 mc9Var = this.a;
        int childCount = mc9Var.getChildCount();
        mn4 mn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mc9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof mn4)) {
                mn4Var = childAt;
            }
        }
        ad9 layoutManager = mc9Var.getLayoutManager();
        if (mn4Var != null && layoutManager != null) {
            mc9Var.removeView(mn4Var);
            this.c.add(mn4Var);
            mc9Var.addView(mn4Var);
            layoutManager.L(mn4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(mn4Var, View.ALPHA, mn4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new aj8(this, mn4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        a52 a52Var = new a52(this, mn4Var, i, (byte) 3);
        this.h.add(a52Var);
        mc9Var.getViewTreeObserver().addOnPreDrawListener(a52Var);
    }
}
