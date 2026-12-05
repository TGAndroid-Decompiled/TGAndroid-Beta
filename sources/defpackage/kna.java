package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kna extends ee9 {
    public final ena a;

    public kna(ena enaVar) {
        this.a = enaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        boolean z;
        boolean z2;
        if (view instanceof fqa) {
            fqa fqaVar = (fqa) view;
            ena enaVar = this.a;
            enaVar.n.getClass();
            int S = RecyclerView.S(fqaVar);
            int i = enaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            fqaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            fqaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            fqaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
