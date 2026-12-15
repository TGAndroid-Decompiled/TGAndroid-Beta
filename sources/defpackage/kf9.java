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
public final class kf9 {
    public final gg9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public kf9(gg9 gg9Var, boolean z) {
        this.a = gg9Var;
        this.e = z;
        gg9Var.setItemsEnterAnimator(this);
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
            gg9 gg9Var = this.a;
            if (i < size) {
                gg9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                gg9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        gg9 gg9Var = this.a;
        int childCount = gg9Var.getChildCount();
        ro4 ro4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = gg9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && (childAt instanceof ro4)) {
                ro4Var = childAt;
            }
        }
        sg9 layoutManager = gg9Var.getLayoutManager();
        if (ro4Var != null && layoutManager != null) {
            gg9Var.removeView(ro4Var);
            this.c.add(ro4Var);
            gg9Var.addView(ro4Var);
            layoutManager.L(ro4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new c98(this, ro4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, ro4Var, i, (byte) 3);
        this.h.add(e52Var);
        gg9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
