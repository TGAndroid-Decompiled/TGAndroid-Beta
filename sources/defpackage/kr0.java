package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kr0 extends hc9 {
    public final byte a;
    public final rr0 b;

    public kr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ioa) {
                    ioa ioaVar = (ioa) view;
                    rr0Var.f.getClass();
                    int S = RecyclerView.S(ioaVar);
                    int i = rr0Var.h.J;
                    if (S < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ioaVar.b0 = z;
                    int i2 = S % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ioaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    ioaVar.a0 = z5;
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
                if (view instanceof ioa) {
                    ioa ioaVar2 = (ioa) view;
                    rr0Var.r.getClass();
                    int S2 = RecyclerView.S(ioaVar2);
                    int i3 = rr0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ioaVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ioaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    ioaVar2.a0 = z5;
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
