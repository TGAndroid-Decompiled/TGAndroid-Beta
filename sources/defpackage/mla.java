package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mla extends hc9 {
    public final gla a;

    public mla(gla glaVar) {
        this.a = glaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        boolean z;
        boolean z2;
        if (view instanceof ioa) {
            ioa ioaVar = (ioa) view;
            gla glaVar = this.a;
            glaVar.n.getClass();
            int S = RecyclerView.S(ioaVar);
            int i = glaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            ioaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ioaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            ioaVar.a0 = z3;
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
