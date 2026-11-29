package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ija extends ga9 {
    public final bja a;
    public final zla b;

    public ija(zla zlaVar, bja bjaVar) {
        this.b = zlaVar;
        this.a = bjaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        boolean z;
        boolean z2;
        bja bjaVar = this.a;
        int i = 0;
        if (bjaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            cja cjaVar = bjaVar.x;
            cjaVar.z1();
            if (S <= cjaVar.U) {
                rect.top = 0;
            } else {
                rect.top = hm.L(2.0f);
            }
            if (!bjaVar.x.C1(S)) {
                i = hm.L(2.0f);
            }
            rect.right = i;
        } else if (view instanceof dma) {
            dma dmaVar = (dma) view;
            bjaVar.h.getClass();
            int S2 = RecyclerView.S(dmaVar);
            int i2 = bjaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            dmaVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dmaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            dmaVar.a0 = z3;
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
