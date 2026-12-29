package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class l34 extends mh9 {
    public final byte a;
    public final u54 b;

    public l34(u54 u54Var, byte b) {
        this.a = b;
        this.b = u54Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        byte b = this.a;
        u54 u54Var = this.b;
        switch (b) {
            case 0:
                int U = RecyclerView.U(view);
                gh9 adapter = u54Var.l0.getAdapter();
                a54 a54Var = u54Var.r0;
                int i = 0;
                if (adapter == a54Var && U == a54Var.M) {
                    rect.set(0, 0, 0, 0);
                    return;
                }
                if (U == 0) {
                    a54Var.getClass();
                }
                rect.left = 0;
                rect.bottom = 0;
                rect.top = nm.M(2.0f);
                b54 b54Var = u54Var.m0;
                a54Var.getClass();
                if (!b54Var.C1(U)) {
                    i = nm.M(2.0f);
                }
                rect.right = i;
                return;
            default:
                i44 i44Var = u54Var.T;
                if (view instanceof odb) {
                    rect.left = nm.M(5.0f);
                    rect.right = nm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > u54Var.V.I && !t9f.h(u54Var.g1).p() && !u54Var.Y0) {
                        rect.top = nm.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof ch9) && !(view instanceof n44)) {
                    if (view instanceof cg0) {
                        rect.bottom = nm.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -i44Var.getPaddingLeft();
                    rect.right = -i44Var.getPaddingRight();
                    if (view instanceof n44) {
                        rect.top = nm.M(8.0f);
                        return;
                    }
                    return;
                }
        }
    }
}
