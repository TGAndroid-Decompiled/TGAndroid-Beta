package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class c4b implements mqa {
    public final byte a;
    public final w45 b;

    public c4b(w45 w45Var, byte b) {
        this.a = b;
        this.b = w45Var;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        w45 w45Var = this.b;
        switch (b) {
            case 0:
                mc9 mc9Var = (mc9) recyclerView;
                sl0.a(mc9Var, canvas, rectF, mc9Var, w45Var);
                return;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                sl0.a(mc9Var2, canvas, rectF, mc9Var2, w45Var);
                return;
        }
    }
}
