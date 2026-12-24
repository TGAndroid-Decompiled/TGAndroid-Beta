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
public final class fh9 {
    public final bi9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public fh9(bi9 bi9Var, boolean z) {
        this.a = bi9Var;
        this.e = z;
        bi9Var.setItemsEnterAnimator(this);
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
            bi9 bi9Var = this.a;
            if (i < size) {
                bi9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                bi9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        bi9 bi9Var = this.a;
        int childCount = bi9Var.getChildCount();
        po4 po4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bi9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof po4)) {
                po4Var = childAt;
            }
        }
        ni9 layoutManager = bi9Var.getLayoutManager();
        if (po4Var != null && layoutManager != null) {
            bi9Var.removeView(po4Var);
            this.c.add(po4Var);
            bi9Var.addView(po4Var);
            layoutManager.L(po4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(po4Var, View.ALPHA, po4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new sa8(this, po4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        y42 y42Var = new y42(this, po4Var, i, (byte) 3);
        this.h.add(y42Var);
        bi9Var.getViewTreeObserver().addOnPreDrawListener(y42Var);
    }
}
