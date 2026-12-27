package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cza extends zo9 {
    public final yya a;
    public final s1b b;

    public cza(s1b s1bVar, yya yyaVar) {
        this.b = s1bVar;
        this.a = yyaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int i;
        yya yyaVar = this.a;
        int i2 = 0;
        if (yyaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            zya zyaVar = yyaVar.s;
            zyaVar.z1();
            if (U <= zyaVar.U) {
                rect.top = 0;
            } else {
                rect.top = an.M(2.0f);
            }
            if (!yyaVar.s.C1(U)) {
                i2 = an.M(2.0f);
            }
            rect.right = i2;
        } else if (view instanceof v1b) {
            yyaVar.f((v1b) view);
            if (s1b.r0(yyaVar)) {
                i = yyaVar.N.b;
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
