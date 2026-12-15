package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tpa extends lg9 {
    public final npa a;

    public tpa(npa npaVar) {
        this.a = npaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        boolean z;
        boolean z2;
        if (view instanceof qsa) {
            qsa qsaVar = (qsa) view;
            npa npaVar = this.a;
            npaVar.n.getClass();
            int T = RecyclerView.T(qsaVar);
            int i = npaVar.r.J;
            boolean z3 = true;
            if (T < i) {
                z = true;
            } else {
                z = false;
            }
            qsaVar.b0 = z;
            int i2 = T % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qsaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            qsaVar.a0 = z3;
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
