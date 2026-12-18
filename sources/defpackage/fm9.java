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
public final class fm9 {
    public final bn9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public fm9(bn9 bn9Var, boolean z) {
        this.a = bn9Var;
        this.e = z;
        bn9Var.setItemsEnterAnimator(this);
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
            bn9 bn9Var = this.a;
            if (i < size) {
                bn9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                bn9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        bn9 bn9Var = this.a;
        int childCount = bn9Var.getChildCount();
        js4 js4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bn9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof js4)) {
                js4Var = childAt;
            }
        }
        nn9 layoutManager = bn9Var.getLayoutManager();
        if (js4Var != null && layoutManager != null) {
            bn9Var.removeView(js4Var);
            this.c.add(js4Var);
            bn9Var.addView(js4Var);
            layoutManager.L(js4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(js4Var, View.ALPHA, js4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new sf8(this, js4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        g62 g62Var = new g62(this, js4Var, i, (byte) 3);
        this.h.add(g62Var);
        bn9Var.getViewTreeObserver().addOnPreDrawListener(g62Var);
    }
}
