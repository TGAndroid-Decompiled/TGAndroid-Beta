package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class c4b implements mqa {
    public final byte a;
    public final v45 b;

    public c4b(v45 v45Var, byte b) {
        this.a = b;
        this.b = v45Var;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        v45 v45Var = this.b;
        switch (b) {
            case 0:
                mc9 mc9Var = (mc9) recyclerView;
                rl0.a(mc9Var, canvas, rectF, mc9Var, v45Var);
                return;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                rl0.a(mc9Var2, canvas, rectF, mc9Var2, v45Var);
                return;
        }
    }
}
