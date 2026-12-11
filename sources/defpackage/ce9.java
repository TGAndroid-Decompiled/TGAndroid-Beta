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
public final class ce9 {
    public final ye9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ce9(ye9 ye9Var, boolean z) {
        this.a = ye9Var;
        this.e = z;
        ye9Var.setItemsEnterAnimator(this);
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
            ye9 ye9Var = this.a;
            if (i < size) {
                ye9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                ye9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        ye9 ye9Var = this.a;
        int childCount = ye9Var.getChildCount();
        ao4 ao4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ye9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof ao4)) {
                ao4Var = childAt;
            }
        }
        kf9 layoutManager = ye9Var.getLayoutManager();
        if (ao4Var != null && layoutManager != null) {
            ye9Var.removeView(ao4Var);
            this.c.add(ao4Var);
            ye9Var.addView(ao4Var);
            layoutManager.L(ao4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(ao4Var, View.ALPHA, ao4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new hj8(this, ao4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, ao4Var, i, (byte) 3);
        this.h.add(e52Var);
        ye9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
