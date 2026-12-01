package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class nla extends hc9 {
    public final gla a;
    public final eoa b;

    public nla(eoa eoaVar, gla glaVar) {
        this.b = eoaVar;
        this.a = glaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        boolean z;
        boolean z2;
        gla glaVar = this.a;
        int i = 0;
        if (glaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            hla hlaVar = glaVar.x;
            hlaVar.z1();
            if (S <= hlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = gl.M(2.0f);
            }
            if (!glaVar.x.C1(S)) {
                i = gl.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof ioa) {
            ioa ioaVar = (ioa) view;
            glaVar.h.getClass();
            int S2 = RecyclerView.S(ioaVar);
            int i2 = glaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            ioaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ioaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            ioaVar.a0 = z3;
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
