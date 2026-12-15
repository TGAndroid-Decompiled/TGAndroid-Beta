package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class upa extends lg9 {
    public final npa a;
    public final nsa b;

    public upa(nsa nsaVar, npa npaVar) {
        this.b = nsaVar;
        this.a = npaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        boolean z;
        boolean z2;
        npa npaVar = this.a;
        int i = 0;
        if (npaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            opa opaVar = npaVar.x;
            opaVar.z1();
            if (T <= opaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            if (!npaVar.x.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof qsa) {
            qsa qsaVar = (qsa) view;
            npaVar.h.getClass();
            int T2 = RecyclerView.T(qsaVar);
            int i2 = npaVar.x.J;
            boolean z3 = true;
            if (T2 < i2) {
                z = true;
            } else {
                z = false;
            }
            qsaVar.b0 = z;
            int i3 = T2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qsaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            qsaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
