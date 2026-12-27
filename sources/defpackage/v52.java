package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class v52 extends fm4 {
    public final byte U;
    public final h42 V;

    public v52(a82 a82Var, cw cwVar) {
        super(0, 0, cwVar);
        this.U = (byte) 2;
        this.V = a82Var;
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
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.U) {
            case 0:
                u52 u52Var = new u52(this, recyclerView.getContext());
                u52Var.a = i;
                v0(u52Var);
                return;
            case 1:
                o62 o62Var = new o62(this, recyclerView.getContext());
                o62Var.a = i;
                v0(o62Var);
                return;
            case 2:
                v72 v72Var = new v72(this, recyclerView.getContext());
                v72Var.a = i;
                v0(v72Var);
                return;
            case 3:
                ea2 ea2Var = new ea2(this, recyclerView.getContext());
                ea2Var.a = i;
                v0(ea2Var);
                return;
            default:
                pa2 pa2Var = new pa2(this, recyclerView.getContext());
                pa2Var.a = i;
                v0(pa2Var);
                return;
        }
    }

    @Override
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(mp9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((a82) this.V).j0.getHeight());
                return;
            default:
                super.y0(mp9Var, iArr);
                return;
        }
    }

    public v52(h42 h42Var, int i, oo9 oo9Var, byte b) {
        super(i, 0, oo9Var);
        this.U = b;
        this.V = h42Var;
    }
}
