package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class v22 extends ve4 {
    public final byte U;
    public final k12 V;

    public v22(x42 x42Var, fu fuVar) {
        super(0, 0, fuVar);
        this.U = (byte) 2;
        this.V = x42Var;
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
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.U) {
            case 0:
                u22 u22Var = new u22(this, recyclerView.getContext());
                u22Var.a = i;
                v0(u22Var);
                return;
            case 1:
                o32 o32Var = new o32(this, recyclerView.getContext());
                o32Var.a = i;
                v0(o32Var);
                return;
            case 2:
                t42 t42Var = new t42(this, recyclerView.getContext());
                t42Var.a = i;
                v0(t42Var);
                return;
            case 3:
                y62 y62Var = new y62(this, recyclerView.getContext());
                y62Var.a = i;
                v0(y62Var);
                return;
            default:
                i72 i72Var = new i72(this, recyclerView.getContext());
                i72Var.a = i;
                v0(i72Var);
                return;
        }
    }

    @Override
    public final void y0(rb9 rb9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(rb9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((x42) this.V).M.getHeight());
                return;
            default:
                super.y0(rb9Var, iArr);
                return;
        }
    }

    public v22(k12 k12Var, int i, ra9 ra9Var, byte b) {
        super(i, 0, ra9Var);
        this.U = b;
        this.V = k12Var;
    }
}
