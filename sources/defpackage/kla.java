package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kla extends ec9 {
    public final dla a;
    public final coa b;

    public kla(coa coaVar, dla dlaVar) {
        this.b = coaVar;
        this.a = dlaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sc9 sc9Var) {
        boolean z;
        boolean z2;
        dla dlaVar = this.a;
        int i = 0;
        if (dlaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            ela elaVar = dlaVar.x;
            elaVar.z1();
            if (S <= elaVar.U) {
                rect.top = 0;
            } else {
                rect.top = gl.M(2.0f);
            }
            if (!dlaVar.x.C1(S)) {
                i = gl.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof foa) {
            foa foaVar = (foa) view;
            dlaVar.h.getClass();
            int S2 = RecyclerView.S(foaVar);
            int i2 = dlaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            foaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            foaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            foaVar.a0 = z3;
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
