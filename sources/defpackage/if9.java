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
public final class if9 {
    public final eg9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public if9(eg9 eg9Var, boolean z) {
        this.a = eg9Var;
        this.e = z;
        eg9Var.setItemsEnterAnimator(this);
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
            eg9 eg9Var = this.a;
            if (i < size) {
                eg9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                eg9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        eg9 eg9Var = this.a;
        int childCount = eg9Var.getChildCount();
        ro4 ro4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = eg9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && (childAt instanceof ro4)) {
                ro4Var = childAt;
            }
        }
        qg9 layoutManager = eg9Var.getLayoutManager();
        if (ro4Var != null && layoutManager != null) {
            eg9Var.removeView(ro4Var);
            this.c.add(ro4Var);
            eg9Var.addView(ro4Var);
            layoutManager.L(ro4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(ro4Var, View.ALPHA, ro4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new a98(this, ro4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, ro4Var, i, (byte) 3);
        this.h.add(e52Var);
        eg9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
