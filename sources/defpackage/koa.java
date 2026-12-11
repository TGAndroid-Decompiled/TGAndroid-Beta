package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class koa extends jf9 {
    public final eoa a;

    public koa(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        boolean z;
        boolean z2;
        if (view instanceof hra) {
            hra hraVar = (hra) view;
            eoa eoaVar = this.a;
            eoaVar.n.getClass();
            int S = RecyclerView.S(hraVar);
            int i = eoaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            hraVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hraVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            hraVar.a0 = z3;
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
