package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lza extends fp9 {
    public final hza a;
    public final a2b b;

    public lza(a2b a2bVar, hza hzaVar) {
        this.b = a2bVar;
        this.a = hzaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int i;
        hza hzaVar = this.a;
        int i2 = 0;
        if (hzaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            iza izaVar = hzaVar.s;
            izaVar.z1();
            if (U <= izaVar.U) {
                rect.top = 0;
            } else {
                rect.top = cn.M(2.0f);
            }
            if (!hzaVar.s.C1(U)) {
                i2 = cn.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof d2b) {
            hzaVar.f((d2b) view);
            if (a2b.r0(hzaVar)) {
                i = hzaVar.N.b;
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
