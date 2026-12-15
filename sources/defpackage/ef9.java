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
public final class ef9 {
    public final ag9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ef9(ag9 ag9Var, boolean z) {
        this.a = ag9Var;
        this.e = z;
        ag9Var.setItemsEnterAnimator(this);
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
            ag9 ag9Var = this.a;
            if (i < size) {
                ag9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                ag9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        ag9 ag9Var = this.a;
        int childCount = ag9Var.getChildCount();
        oo4 oo4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ag9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && (childAt instanceof oo4)) {
                oo4Var = childAt;
            }
        }
        mg9 layoutManager = ag9Var.getLayoutManager();
        if (oo4Var != null && layoutManager != null) {
            ag9Var.removeView(oo4Var);
            this.c.add(oo4Var);
            ag9Var.addView(oo4Var);
            layoutManager.L(oo4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(oo4Var, View.ALPHA, oo4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new w88(this, oo4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, oo4Var, i, (byte) 3);
        this.h.add(e52Var);
        ag9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
