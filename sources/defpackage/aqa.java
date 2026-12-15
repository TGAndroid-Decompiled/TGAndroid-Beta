package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class aqa extends rg9 {
    public final tpa a;
    public final tsa b;

    public aqa(tsa tsaVar, tpa tpaVar) {
        this.b = tsaVar;
        this.a = tpaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        boolean z;
        boolean z2;
        tpa tpaVar = this.a;
        int i = 0;
        if (tpaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            upa upaVar = tpaVar.x;
            upaVar.z1();
            if (T <= upaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            if (!tpaVar.x.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof wsa) {
            wsa wsaVar = (wsa) view;
            tpaVar.h.getClass();
            int T2 = RecyclerView.T(wsaVar);
            int i2 = tpaVar.x.J;
            boolean z3 = true;
            if (T2 < i2) {
                z = true;
            } else {
                z = false;
            }
            wsaVar.b0 = z;
            int i3 = T2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wsaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            wsaVar.a0 = z3;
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
