package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class b4b implements lqa {
    public final byte a;
    public final u45 b;

    public b4b(u45 u45Var, byte b) {
        this.a = b;
        this.b = u45Var;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        u45 u45Var = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = (lc9) recyclerView;
                rl0.a(lc9Var, canvas, rectF, lc9Var, u45Var);
                return;
            default:
                lc9 lc9Var2 = (lc9) recyclerView;
                rl0.a(lc9Var2, canvas, rectF, lc9Var2, u45Var);
                return;
        }
    }
}
