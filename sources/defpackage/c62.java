package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class c62 extends mm4 {
    public final byte U;
    public final o42 V;

    public c62(h82 h82Var, ew ewVar) {
        super(0, 0, ewVar);
        this.U = (byte) 2;
        this.V = h82Var;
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
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.U) {
            case 0:
                b62 b62Var = new b62(this, recyclerView.getContext());
                b62Var.a = i;
                v0(b62Var);
                return;
            case 1:
                v62 v62Var = new v62(this, recyclerView.getContext());
                v62Var.a = i;
                v0(v62Var);
                return;
            case 2:
                c82 c82Var = new c82(this, recyclerView.getContext());
                c82Var.a = i;
                v0(c82Var);
                return;
            case 3:
                la2 la2Var = new la2(this, recyclerView.getContext());
                la2Var.a = i;
                v0(la2Var);
                return;
            default:
                wa2 wa2Var = new wa2(this, recyclerView.getContext());
                wa2Var.a = i;
                v0(wa2Var);
                return;
        }
    }

    @Override
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(sp9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((h82) this.V).j0.getHeight());
                return;
            default:
                super.y0(sp9Var, iArr);
                return;
        }
    }

    public c62(o42 o42Var, int i, uo9 uo9Var, byte b) {
        super(i, 0, uo9Var);
        this.U = b;
        this.V = o42Var;
    }
}
