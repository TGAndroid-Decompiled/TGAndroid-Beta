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
public final class hf9 {
    public final dg9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public hf9(dg9 dg9Var, boolean z) {
        this.a = dg9Var;
        this.e = z;
        dg9Var.setItemsEnterAnimator(this);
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
            dg9 dg9Var = this.a;
            if (i < size) {
                dg9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                dg9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        dg9 dg9Var = this.a;
        int childCount = dg9Var.getChildCount();
        qo4 qo4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = dg9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && (childAt instanceof qo4)) {
                qo4Var = childAt;
            }
        }
        pg9 layoutManager = dg9Var.getLayoutManager();
        if (qo4Var != null && layoutManager != null) {
            dg9Var.removeView(qo4Var);
            this.c.add(qo4Var);
            dg9Var.addView(qo4Var);
            layoutManager.L(qo4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(qo4Var, View.ALPHA, qo4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new z88(this, qo4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, qo4Var, i, (byte) 3);
        this.h.add(e52Var);
        dg9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
