package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class hka extends db9 {
    public final aka a;
    public final yma b;

    public hka(yma ymaVar, aka akaVar) {
        this.b = ymaVar;
        this.a = akaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        boolean z;
        boolean z2;
        aka akaVar = this.a;
        int i = 0;
        if (akaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            bka bkaVar = akaVar.x;
            bkaVar.z1();
            if (S <= bkaVar.U) {
                rect.top = 0;
            } else {
                rect.top = hl.M(2.0f);
            }
            if (!akaVar.x.C1(S)) {
                i = hl.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof cna) {
            cna cnaVar = (cna) view;
            akaVar.h.getClass();
            int S2 = RecyclerView.S(cnaVar);
            int i2 = akaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            cnaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cnaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            cnaVar.a0 = z3;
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
