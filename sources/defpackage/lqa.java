package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lqa extends mh9 {
    public final hqa a;
    public final nsa b;

    public lqa(nsa nsaVar, hqa hqaVar) {
        this.b = nsaVar;
        this.a = hqaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        int i;
        hqa hqaVar = this.a;
        int i2 = 0;
        if (hqaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            iqa iqaVar = hqaVar.s;
            iqaVar.z1();
            if (U <= iqaVar.U) {
                rect.top = 0;
            } else {
                rect.top = nm.M(2.0f);
            }
            if (!hqaVar.s.C1(U)) {
                i2 = nm.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof qsa) {
            hqaVar.f((qsa) view);
            if (nsa.s0(hqaVar)) {
                i = hqaVar.N.b;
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
