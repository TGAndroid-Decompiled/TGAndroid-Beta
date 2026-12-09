package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class soa extends sf9 {
    public final loa a;
    public final kra b;

    public soa(kra kraVar, loa loaVar) {
        this.b = kraVar;
        this.a = loaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        boolean z;
        boolean z2;
        loa loaVar = this.a;
        int i = 0;
        if (loaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            moa moaVar = loaVar.x;
            moaVar.z1();
            if (S <= moaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            if (!loaVar.x.C1(S)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof ora) {
            ora oraVar = (ora) view;
            loaVar.h.getClass();
            int S2 = RecyclerView.S(oraVar);
            int i2 = loaVar.x.J;
            boolean z3 = true;
            if (S2 < i2) {
                z = true;
            } else {
                z = false;
            }
            oraVar.b0 = z;
            int i3 = S2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            oraVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            oraVar.a0 = z3;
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
