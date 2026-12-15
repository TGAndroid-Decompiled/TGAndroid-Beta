package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class is0 extends lg9 {
    public final byte a;
    public final ps0 b;

    public is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof qsa) {
                    qsa qsaVar = (qsa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(qsaVar);
                    int i = ps0Var.h.J;
                    if (T < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qsaVar.b0 = z;
                    int i2 = T % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qsaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    qsaVar.a0 = z5;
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
                if (view instanceof qsa) {
                    qsa qsaVar2 = (qsa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(qsaVar2);
                    int i3 = ps0Var.s.J;
                    if (T2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qsaVar2.b0 = z3;
                    int i4 = T2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qsaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    qsaVar2.a0 = z5;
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
