package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class r32 extends we4 {
    public final byte U;
    public final g22 V;

    public r32(t52 t52Var, fv fvVar) {
        super(0, 0, fvVar);
        this.U = (byte) 2;
        this.V = t52Var;
    }

    @Override
    public final int[] t(View view, Rect rect) {
        switch (this.U) {
            case 3:
                int B = this.n - B();
                int top = (view.getTop() + rect.top) - view.getScrollY();
                int min = Math.min(0, top);
                int max = Math.max(0, (rect.height() + top) - B);
                if (min == 0) {
                    min = Math.min(top, max);
                }
                return new int[]{0, min};
            default:
                return super.t(view, rect);
        }
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.U) {
            case 0:
                q32 q32Var = new q32(this, recyclerView.getContext());
                q32Var.a = i;
                v0(q32Var);
                return;
            case 1:
                k42 k42Var = new k42(this, recyclerView.getContext());
                k42Var.a = i;
                v0(k42Var);
                return;
            case 2:
                p52 p52Var = new p52(this, recyclerView.getContext());
                p52Var.a = i;
                v0(p52Var);
                return;
            case 3:
                u72 u72Var = new u72(this, recyclerView.getContext());
                u72Var.a = i;
                v0(u72Var);
                return;
            default:
                e82 e82Var = new e82(this, recyclerView.getContext());
                e82Var.a = i;
                v0(e82Var);
                return;
        }
    }

    @Override
    public final void y0(ua9 ua9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(ua9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((t52) this.V).M.getHeight());
                return;
            default:
                super.y0(ua9Var, iArr);
                return;
        }
    }

    public r32(g22 g22Var, int i, u99 u99Var, byte b) {
        super(i, 0, u99Var);
        this.U = b;
        this.V = g22Var;
    }
}
