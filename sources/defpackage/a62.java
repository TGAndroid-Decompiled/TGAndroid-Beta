package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class a62 extends km4 {
    public final byte U;
    public final m42 V;

    public a62(f82 f82Var, ew ewVar) {
        super(0, 0, ewVar);
        this.U = (byte) 2;
        this.V = f82Var;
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
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.U) {
            case 0:
                z52 z52Var = new z52(this, recyclerView.getContext());
                z52Var.a = i;
                v0(z52Var);
                return;
            case 1:
                t62 t62Var = new t62(this, recyclerView.getContext());
                t62Var.a = i;
                v0(t62Var);
                return;
            case 2:
                a82 a82Var = new a82(this, recyclerView.getContext());
                a82Var.a = i;
                v0(a82Var);
                return;
            case 3:
                ja2 ja2Var = new ja2(this, recyclerView.getContext());
                ja2Var.a = i;
                v0(ja2Var);
                return;
            default:
                ua2 ua2Var = new ua2(this, recyclerView.getContext());
                ua2Var.a = i;
                v0(ua2Var);
                return;
        }
    }

    @Override
    public final void y0(so9 so9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(so9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((f82) this.V).j0.getHeight());
                return;
            default:
                super.y0(so9Var, iArr);
                return;
        }
    }

    public a62(m42 m42Var, int i, un9 un9Var, byte b) {
        super(i, 0, un9Var);
        this.U = b;
        this.V = m42Var;
    }
}
