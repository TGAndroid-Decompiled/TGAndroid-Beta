package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cma extends zc9 {
    public final wla a;

    public cma(wla wlaVar) {
        this.a = wlaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        boolean z;
        boolean z2;
        if (view instanceof yoa) {
            yoa yoaVar = (yoa) view;
            wla wlaVar = this.a;
            wlaVar.n.getClass();
            int S = RecyclerView.S(yoaVar);
            int i = wlaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            yoaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yoaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            yoaVar.a0 = z3;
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
