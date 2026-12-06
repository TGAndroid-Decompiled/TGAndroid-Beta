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
public final class gd9 {
    public final ce9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public gd9(ce9 ce9Var, boolean z) {
        this.a = ce9Var;
        this.e = z;
        ce9Var.setItemsEnterAnimator(this);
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
            ce9 ce9Var = this.a;
            if (i < size) {
                ce9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                ce9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        ce9 ce9Var = this.a;
        int childCount = ce9Var.getChildCount();
        wn4 wn4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ce9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof wn4)) {
                wn4Var = childAt;
            }
        }
        pe9 layoutManager = ce9Var.getLayoutManager();
        if (wn4Var != null && layoutManager != null) {
            ce9Var.removeView(wn4Var);
            this.c.add(wn4Var);
            ce9Var.addView(wn4Var);
            layoutManager.L(wn4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(wn4Var, View.ALPHA, wn4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new li8(this, wn4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, wn4Var, i, (byte) 3);
        this.h.add(e52Var);
        ce9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
