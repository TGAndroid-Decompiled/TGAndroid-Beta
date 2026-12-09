package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class h42 extends eh4 {
    public final byte U;
    public final t22 V;

    public h42(l62 l62Var, cv cvVar) {
        super(0, 0, cvVar);
        this.U = (byte) 2;
        this.V = l62Var;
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
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.U) {
            case 0:
                g42 g42Var = new g42(this, recyclerView.getContext());
                g42Var.a = i;
                v0(g42Var);
                return;
            case 1:
                a52 a52Var = new a52(this, recyclerView.getContext());
                a52Var.a = i;
                v0(a52Var);
                return;
            case 2:
                g62 g62Var = new g62(this, recyclerView.getContext());
                g62Var.a = i;
                v0(g62Var);
                return;
            case 3:
                o82 o82Var = new o82(this, recyclerView.getContext());
                o82Var.a = i;
                v0(o82Var);
                return;
            default:
                y82 y82Var = new y82(this, recyclerView.getContext());
                y82Var.a = i;
                v0(y82Var);
                return;
        }
    }

    @Override
    public final void y0(fg9 fg9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(fg9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((l62) this.V).g0.getHeight());
                return;
            default:
                super.y0(fg9Var, iArr);
                return;
        }
    }

    public h42(t22 t22Var, int i, hf9 hf9Var, byte b) {
        super(i, 0, hf9Var);
        this.U = b;
        this.V = t22Var;
    }
}
