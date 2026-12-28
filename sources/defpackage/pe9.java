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
public final class pe9 {
    public final kf9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public pe9(kf9 kf9Var, boolean z) {
        this.a = kf9Var;
        this.e = z;
        kf9Var.setItemsEnterAnimator(this);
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
            kf9 kf9Var = this.a;
            if (i < size) {
                kf9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
                i++;
            } else {
                arrayList3.clear();
                this.b.clear();
                kf9Var.invalidate();
                this.d = true;
                return;
            }
        }
    }

    public final void b(int i) {
        Animator ofFloat;
        kf9 kf9Var = this.a;
        int childCount = kf9Var.getChildCount();
        kp4 kp4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = kf9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof kp4)) {
                kp4Var = childAt;
            }
        }
        vf9 layoutManager = kf9Var.getLayoutManager();
        if (kp4Var != null && layoutManager != null) {
            kf9Var.removeView(kp4Var);
            this.c.add(kp4Var);
            kf9Var.addView(kp4Var);
            layoutManager.L(kp4Var);
            if (this.f) {
                ofFloat = ObjectAnimator.ofFloat(kp4Var, View.ALPHA, kp4Var.getAlpha(), 0.0f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ofFloat.addListener(new e98(this, kp4Var, layoutManager));
            ofFloat.start();
            i--;
        }
        y42 y42Var = new y42(this, kp4Var, i, (byte) 3);
        this.h.add(y42Var);
        kf9Var.getViewTreeObserver().addOnPreDrawListener(y42Var);
    }
}
