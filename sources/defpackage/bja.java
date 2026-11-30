package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bja extends x99 {
    public final uia a;
    public final sla b;

    public bja(sla slaVar, uia uiaVar) {
        this.b = slaVar;
        this.a = uiaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        boolean z;
        boolean z2;
        uia uiaVar = this.a;
        int i = 0;
        if (uiaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            via viaVar = uiaVar.x;
            viaVar.z1();
            if (S <= viaVar.U) {
                rect.top = 0;
            } else {
                rect.top = gl.M(2.0f);
            }
            if (!uiaVar.x.C1(S)) {
                i = gl.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof vla) {
            vla vlaVar = (vla) view;
            uiaVar.h.getClass();
            int S2 = RecyclerView.S(vlaVar);
            int i2 = uiaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            vlaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            vlaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            vlaVar.a0 = z3;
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
