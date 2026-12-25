package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lya extends fo9 {
    public final hya a;
    public final a1b b;

    public lya(a1b a1bVar, hya hyaVar) {
        this.b = a1bVar;
        this.a = hyaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int i;
        hya hyaVar = this.a;
        int i2 = 0;
        if (hyaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            iya iyaVar = hyaVar.s;
            iyaVar.z1();
            if (U <= iyaVar.U) {
                rect.top = 0;
            } else {
                rect.top = cn.M(2.0f);
            }
            if (!hyaVar.s.C1(U)) {
                i2 = cn.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof d1b) {
            hyaVar.f((d1b) view);
            if (a1b.r0(hyaVar)) {
                i = hyaVar.N.b;
            } else {
                i = 0;
            }
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
