package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class is0 extends og9 {
    public final byte a;
    public final ps0 b;

    public is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof tsa) {
                    tsa tsaVar = (tsa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(tsaVar);
                    int i = ps0Var.h.J;
                    if (T < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tsaVar.b0 = z;
                    int i2 = T % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tsaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    tsaVar.a0 = z5;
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
                return;
            default:
                if (view instanceof tsa) {
                    tsa tsaVar2 = (tsa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(tsaVar2);
                    int i3 = ps0Var.s.J;
                    if (T2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tsaVar2.b0 = z3;
                    int i4 = T2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tsaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    tsaVar2.a0 = z5;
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
                return;
        }
    }
}
