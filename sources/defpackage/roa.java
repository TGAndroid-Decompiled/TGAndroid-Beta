package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class roa extends sf9 {
    public final loa a;

    public roa(loa loaVar) {
        this.a = loaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        boolean z;
        boolean z2;
        if (view instanceof ora) {
            ora oraVar = (ora) view;
            loa loaVar = this.a;
            loaVar.n.getClass();
            int S = RecyclerView.S(oraVar);
            int i = loaVar.r.J;
            boolean z3 = true;
            if (S < i) {
                z = true;
            } else {
                z = false;
            }
            oraVar.b0 = z;
            int i2 = S % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            oraVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            oraVar.a0 = z3;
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
