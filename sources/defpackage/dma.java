package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class dma extends zc9 {
    public final wla a;
    public final uoa b;

    public dma(uoa uoaVar, wla wlaVar) {
        this.b = uoaVar;
        this.a = wlaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        boolean z;
        boolean z2;
        wla wlaVar = this.a;
        int i = 0;
        if (wlaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            xla xlaVar = wlaVar.x;
            xlaVar.z1();
            if (S <= xlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = pl.M(2.0f);
            }
            if (!wlaVar.x.C1(S)) {
                i = pl.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof yoa) {
            yoa yoaVar = (yoa) view;
            wlaVar.h.getClass();
            int S2 = RecyclerView.S(yoaVar);
            int i2 = wlaVar.x.J;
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
