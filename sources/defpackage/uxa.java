package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class uxa extends mn9 {
    public final qxa a;
    public final m0b b;

    public uxa(m0b m0bVar, qxa qxaVar) {
        this.b = m0bVar;
        this.a = qxaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int i;
        qxa qxaVar = this.a;
        int i2 = 0;
        if (qxaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            rxa rxaVar = qxaVar.s;
            rxaVar.z1();
            if (U <= rxaVar.U) {
                rect.top = 0;
            } else {
                rect.top = cm.M(2.0f);
            }
            if (!qxaVar.s.C1(U)) {
                i2 = cm.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof p0b) {
            qxaVar.f((p0b) view);
            if (m0b.q0(qxaVar)) {
                i = qxaVar.N.b;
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
