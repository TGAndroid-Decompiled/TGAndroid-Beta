package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class loa extends jf9 {
    public final eoa a;
    public final era b;

    public loa(era eraVar, eoa eoaVar) {
        this.b = eraVar;
        this.a = eoaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        boolean z;
        boolean z2;
        eoa eoaVar = this.a;
        int i = 0;
        if (eoaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            foa foaVar = eoaVar.x;
            foaVar.z1();
            if (S <= foaVar.U) {
                rect.top = 0;
            } else {
                rect.top = am.M(2.0f);
            }
            if (!eoaVar.x.C1(S)) {
                i = am.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof hra) {
            hra hraVar = (hra) view;
            eoaVar.h.getClass();
            int S2 = RecyclerView.S(hraVar);
            int i2 = eoaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            hraVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hraVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            hraVar.a0 = z3;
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
