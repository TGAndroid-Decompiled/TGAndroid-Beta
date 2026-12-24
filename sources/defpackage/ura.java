package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ura extends mi9 {
    public final qra a;
    public final kua b;

    public ura(kua kuaVar, qra qraVar) {
        this.b = kuaVar;
        this.a = qraVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int i;
        qra qraVar = this.a;
        int i2 = 0;
        if (qraVar.h.getAdapter() == this.b.E) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            rra rraVar = qraVar.s;
            rraVar.z1();
            if (U <= rraVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            if (!qraVar.s.C1(U)) {
                i2 = bm.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof nua) {
            qraVar.f((nua) view);
            if (kua.r0(qraVar)) {
                i = qraVar.K.b;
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
