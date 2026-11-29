package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class hja extends ga9 {
    public final bja a;

    public hja(bja bjaVar) {
        this.a = bjaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        boolean z;
        boolean z2;
        if (view instanceof dma) {
            dma dmaVar = (dma) view;
            bja bjaVar = this.a;
            bjaVar.n.getClass();
            int S = RecyclerView.S(dmaVar);
            int i = bjaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            dmaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dmaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            dmaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
