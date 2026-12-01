package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mla extends ic9 {
    public final gla a;

    public mla(gla glaVar) {
        this.a = glaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        boolean z;
        boolean z2;
        if (view instanceof joa) {
            joa joaVar = (joa) view;
            gla glaVar = this.a;
            glaVar.n.getClass();
            int S = RecyclerView.S(joaVar);
            int i = glaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            joaVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            joaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            joaVar.a0 = z3;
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
