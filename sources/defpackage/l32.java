package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class l32 extends rf4 {
    public final byte U;
    public final x12 V;

    public l32(p52 p52Var, eu euVar) {
        super(0, 0, euVar);
        this.U = (byte) 2;
        this.V = p52Var;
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
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.U) {
            case 0:
                k32 k32Var = new k32(this, recyclerView.getContext());
                k32Var.a = i;
                v0(k32Var);
                return;
            case 1:
                e42 e42Var = new e42(this, recyclerView.getContext());
                e42Var.a = i;
                v0(e42Var);
                return;
            case 2:
                k52 k52Var = new k52(this, recyclerView.getContext());
                k52Var.a = i;
                v0(k52Var);
                return;
            case 3:
                s72 s72Var = new s72(this, recyclerView.getContext());
                s72Var.a = i;
                v0(s72Var);
                return;
            default:
                c82 c82Var = new c82(this, recyclerView.getContext());
                c82Var.a = i;
                v0(c82Var);
                return;
        }
    }

    @Override
    public final void y0(vc9 vc9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(vc9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((p52) this.V).g0.getHeight());
                return;
            default:
                super.y0(vc9Var, iArr);
                return;
        }
    }

    public l32(x12 x12Var, int i, tb9 tb9Var, byte b) {
        super(i, 0, tb9Var);
        this.U = b;
        this.V = x12Var;
    }
}
