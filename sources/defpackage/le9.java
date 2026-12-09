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
public final class le9 {
    public final hf9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public le9(hf9 hf9Var, boolean z) {
        this.a = hf9Var;
        this.e = z;
        hf9Var.setItemsEnterAnimator(this);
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
            hf9 hf9Var = this.a;
            if (i < size) {
                hf9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                hf9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        hf9 hf9Var = this.a;
        int childCount = hf9Var.getChildCount();
        bo4 bo4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hf9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof bo4)) {
                bo4Var = childAt;
            }
        }
        tf9 layoutManager = hf9Var.getLayoutManager();
        if (bo4Var != null && layoutManager != null) {
            hf9Var.removeView(bo4Var);
            this.c.add(bo4Var);
            hf9Var.addView(bo4Var);
            layoutManager.L(bo4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(bo4Var, View.ALPHA, bo4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new qj8(this, bo4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        i52 i52Var = new i52(this, bo4Var, i, (byte) 3);
        this.h.add(i52Var);
        hf9Var.getViewTreeObserver().addOnPreDrawListener(i52Var);
    }
}
