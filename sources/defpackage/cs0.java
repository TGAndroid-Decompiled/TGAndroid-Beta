package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cs0 extends oe9 {
    public final byte a;
    public final js0 b;

    public cs0(js0 js0Var, byte b) {
        this.a = b;
        this.b = js0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        js0 js0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof sqa) {
                    sqa sqaVar = (sqa) view;
                    js0Var.f.getClass();
                    int S = RecyclerView.S(sqaVar);
                    int i = js0Var.h.J;
                    if (S < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sqaVar.b0 = z;
                    int i2 = S % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sqaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    sqaVar.a0 = z5;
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
                if (view instanceof sqa) {
                    sqa sqaVar2 = (sqa) view;
                    js0Var.r.getClass();
                    int S2 = RecyclerView.S(sqaVar2);
                    int i3 = js0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sqaVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sqaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    sqaVar2.a0 = z5;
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
