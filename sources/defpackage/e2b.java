package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class e2b implements ooa {
    public final byte a;
    public final d35 b;

    public e2b(d35 d35Var, byte b) {
        this.a = b;
        this.b = d35Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        d35 d35Var = this.b;
        switch (b) {
            case 0:
                ra9 ra9Var = (ra9) recyclerView;
                uk0.a(ra9Var, canvas, rectF, ra9Var, d35Var);
                return;
            default:
                ra9 ra9Var2 = (ra9) recyclerView;
                uk0.a(ra9Var2, canvas, rectF, ra9Var2, d35Var);
                return;
        }
    }
}
