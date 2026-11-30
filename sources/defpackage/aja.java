package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class aja extends x99 {
    public final uia a;

    public aja(uia uiaVar) {
        this.a = uiaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        boolean z;
        boolean z2;
        if (view instanceof vla) {
            vla vlaVar = (vla) view;
            uia uiaVar = this.a;
            uiaVar.n.getClass();
            int S = RecyclerView.S(vlaVar);
            int i = uiaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            vlaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            vlaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            vlaVar.a0 = z3;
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
