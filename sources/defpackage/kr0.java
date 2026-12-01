package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kr0 extends ic9 {
    public final byte a;
    public final rr0 b;

    public kr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof joa) {
                    joa joaVar = (joa) view;
                    rr0Var.f.getClass();
                    int S = RecyclerView.S(joaVar);
                    int i = rr0Var.h.J;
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
                        z5 = false;
                    }
                    joaVar.a0 = z5;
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
                if (view instanceof joa) {
                    joa joaVar2 = (joa) view;
                    rr0Var.r.getClass();
                    int S2 = RecyclerView.S(joaVar2);
                    int i3 = rr0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    joaVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    joaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    joaVar2.a0 = z5;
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
