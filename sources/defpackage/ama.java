package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ama extends yc9 {
    public final ula a;

    public ama(ula ulaVar) {
        this.a = ulaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        boolean z;
        boolean z2;
        if (view instanceof xoa) {
            xoa xoaVar = (xoa) view;
            ula ulaVar = this.a;
            ulaVar.n.getClass();
            int S = RecyclerView.S(xoaVar);
            int i = ulaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            xoaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            xoaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            xoaVar.a0 = z3;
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
