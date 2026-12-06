package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d42 extends ah4 {
    public final byte U;
    public final p22 V;

    public d42(h62 h62Var, xu xuVar) {
        super(0, 0, xuVar);
        this.U = (byte) 2;
        this.V = h62Var;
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
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.U) {
            case 0:
                c42 c42Var = new c42(this, recyclerView.getContext());
                c42Var.a = i;
                v0(c42Var);
                return;
            case 1:
                w42 w42Var = new w42(this, recyclerView.getContext());
                w42Var.a = i;
                v0(w42Var);
                return;
            case 2:
                c62 c62Var = new c62(this, recyclerView.getContext());
                c62Var.a = i;
                v0(c62Var);
                return;
            case 3:
                k82 k82Var = new k82(this, recyclerView.getContext());
                k82Var.a = i;
                v0(k82Var);
                return;
            default:
                u82 u82Var = new u82(this, recyclerView.getContext());
                u82Var.a = i;
                v0(u82Var);
                return;
        }
    }

    @Override
    public final void y0(bf9 bf9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(bf9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((h62) this.V).g0.getHeight());
                return;
            default:
                super.y0(bf9Var, iArr);
                return;
        }
    }

    public d42(p22 p22Var, int i, ce9 ce9Var, byte b) {
        super(i, 0, ce9Var);
        this.U = b;
        this.V = p22Var;
    }
}
