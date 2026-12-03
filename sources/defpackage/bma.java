package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bma extends yc9 {
    public final ula a;
    public final toa b;

    public bma(toa toaVar, ula ulaVar) {
        this.b = toaVar;
        this.a = ulaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        boolean z;
        boolean z2;
        ula ulaVar = this.a;
        int i = 0;
        if (ulaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            vla vlaVar = ulaVar.x;
            vlaVar.z1();
            if (S <= vlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = ol.M(2.0f);
            }
            if (!ulaVar.x.C1(S)) {
                i = ol.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof xoa) {
            xoa xoaVar = (xoa) view;
            ulaVar.h.getClass();
            int S2 = RecyclerView.S(xoaVar);
            int i2 = ulaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            xoaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            xoaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            xoaVar.a0 = z3;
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
