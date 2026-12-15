package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class d8b implements gua {
    public final byte a;
    public final g75 b;

    public d8b(g75 g75Var, byte b) {
        this.a = b;
        this.b = g75Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        g75 g75Var = this.b;
        switch (b) {
            case 0:
                dg9 dg9Var = (dg9) recyclerView;
                em0.a(dg9Var, canvas, rectF, dg9Var, g75Var);
                return;
            default:
                dg9 dg9Var2 = (dg9) recyclerView;
                em0.a(dg9Var2, canvas, rectF, dg9Var2, g75Var);
                return;
        }
    }
}
