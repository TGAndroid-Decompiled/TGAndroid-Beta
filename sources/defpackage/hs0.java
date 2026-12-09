package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class hs0 extends sf9 {
    public final byte a;
    public final os0 b;

    public hs0(os0 os0Var, byte b) {
        this.a = b;
        this.b = os0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ora) {
                    ora oraVar = (ora) view;
                    os0Var.f.getClass();
                    int S = RecyclerView.S(oraVar);
                    int i = os0Var.h.J;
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
                        z5 = false;
                    }
                    oraVar.a0 = z5;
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
                if (view instanceof ora) {
                    ora oraVar2 = (ora) view;
                    os0Var.r.getClass();
                    int S2 = RecyclerView.S(oraVar2);
                    int i3 = os0Var.s.J;
                    if (S2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    oraVar2.b0 = z3;
                    int i4 = S2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    oraVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    oraVar2.a0 = z5;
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
