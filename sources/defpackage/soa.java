package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class soa extends uf9 {
    public final ooa a;
    public final uqa b;

    public soa(uqa uqaVar, ooa ooaVar) {
        this.b = uqaVar;
        this.a = ooaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        int i;
        ooa ooaVar = this.a;
        int i2 = 0;
        if (ooaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            poa poaVar = ooaVar.s;
            poaVar.z1();
            if (U <= poaVar.U) {
                rect.top = 0;
            } else {
                rect.top = nm.M(2.0f);
            }
            if (!ooaVar.s.C1(U)) {
                i2 = nm.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof xqa) {
            ooaVar.f((xqa) view);
            if (uqa.s0(ooaVar)) {
                i = ooaVar.N.b;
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
