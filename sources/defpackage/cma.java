package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cma extends zc9 {
    public final vla a;
    public final uoa b;

    public cma(uoa uoaVar, vla vlaVar) {
        this.b = uoaVar;
        this.a = vlaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        boolean z;
        boolean z2;
        vla vlaVar = this.a;
        int i = 0;
        if (vlaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            wla wlaVar = vlaVar.x;
            wlaVar.z1();
            if (S <= wlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = ol.M(2.0f);
            }
            if (!vlaVar.x.C1(S)) {
                i = ol.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof yoa) {
            yoa yoaVar = (yoa) view;
            vlaVar.h.getClass();
            int S2 = RecyclerView.S(yoaVar);
            int i2 = vlaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            yoaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yoaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            yoaVar.a0 = z3;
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
