package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class f52 extends il4 {
    public final byte U;
    public final r32 V;

    public f52(k72 k72Var, ev evVar) {
        super(0, 0, evVar);
        this.U = (byte) 2;
        this.V = k72Var;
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
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.U) {
            case 0:
                e52 e52Var = new e52(this, recyclerView.getContext());
                e52Var.a = i;
                v0(e52Var);
                return;
            case 1:
                y52 y52Var = new y52(this, recyclerView.getContext());
                y52Var.a = i;
                v0(y52Var);
                return;
            case 2:
                f72 f72Var = new f72(this, recyclerView.getContext());
                f72Var.a = i;
                v0(f72Var);
                return;
            case 3:
                o92 o92Var = new o92(this, recyclerView.getContext());
                o92Var.a = i;
                v0(o92Var);
                return;
            default:
                z92 z92Var = new z92(this, recyclerView.getContext());
                z92Var.a = i;
                v0(z92Var);
                return;
        }
    }

    @Override
    public final void y0(zn9 zn9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(zn9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((k72) this.V).j0.getHeight());
                return;
            default:
                super.y0(zn9Var, iArr);
                return;
        }
    }

    public f52(r32 r32Var, int i, bn9 bn9Var, byte b) {
        super(i, 0, bn9Var);
        this.U = b;
        this.V = r32Var;
    }
}
