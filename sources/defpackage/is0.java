package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class is0 extends rg9 {
    public final byte a;
    public final ps0 b;

    public is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.a;
        boolean z5 = true;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof wsa) {
                    wsa wsaVar = (wsa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(wsaVar);
                    int i = ps0Var.h.J;
                    if (T < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wsaVar.b0 = z;
                    int i2 = T % i;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wsaVar.W = z2;
                    if (i2 != i - 1) {
                        z5 = false;
                    }
                    wsaVar.a0 = z5;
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
                if (view instanceof wsa) {
                    wsa wsaVar2 = (wsa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(wsaVar2);
                    int i3 = ps0Var.s.J;
                    if (T2 < i3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    wsaVar2.b0 = z3;
                    int i4 = T2 % i3;
                    if (i4 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    wsaVar2.W = z4;
                    if (i4 != i3 - 1) {
                        z5 = false;
                    }
                    wsaVar2.a0 = z5;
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
