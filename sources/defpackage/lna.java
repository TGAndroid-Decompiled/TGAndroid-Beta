package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lna extends ee9 {
    public final ena a;
    public final bqa b;

    public lna(bqa bqaVar, ena enaVar) {
        this.b = bqaVar;
        this.a = enaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        boolean z;
        boolean z2;
        ena enaVar = this.a;
        int i = 0;
        if (enaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            fna fnaVar = enaVar.x;
            fnaVar.z1();
            if (S <= fnaVar.U) {
                rect.top = 0;
            } else {
                rect.top = pl.M(2.0f);
            }
            if (!enaVar.x.C1(S)) {
                i = pl.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof fqa) {
            fqa fqaVar = (fqa) view;
            enaVar.h.getClass();
            int S2 = RecyclerView.S(fqaVar);
            int i2 = enaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            fqaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            fqaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            fqaVar.a0 = z3;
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
