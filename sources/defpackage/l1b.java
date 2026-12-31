package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class l1b implements nna {
    public final byte a;
    public final d65 b;

    public l1b(d65 d65Var, byte b) {
        this.a = b;
        this.b = d65Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        d65 d65Var = this.b;
        switch (b) {
            case 0:
                rb9 rb9Var = (rb9) recyclerView;
                pm0.a(rb9Var, canvas, rectF, rb9Var, d65Var);
                return;
            default:
                rb9 rb9Var2 = (rb9) recyclerView;
                pm0.a(rb9Var2, canvas, rectF, rb9Var2, d65Var);
                return;
        }
    }
}
