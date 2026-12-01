package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class f3b implements spa {
    public final byte a;
    public final a45 b;

    public f3b(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                qb9 qb9Var = (qb9) recyclerView;
                fl0.a(qb9Var, canvas, rectF, qb9Var, a45Var);
                return;
            default:
                qb9 qb9Var2 = (qb9) recyclerView;
                fl0.a(qb9Var2, canvas, rectF, qb9Var2, a45Var);
                return;
        }
    }
}
