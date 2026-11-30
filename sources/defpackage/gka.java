package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gka extends db9 {
    public final aka a;

    public gka(aka akaVar) {
        this.a = akaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        boolean z;
        boolean z2;
        if (view instanceof cna) {
            cna cnaVar = (cna) view;
            aka akaVar = this.a;
            akaVar.n.getClass();
            int S = RecyclerView.S(cnaVar);
            int i = akaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            cnaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cnaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            cnaVar.a0 = z3;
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
