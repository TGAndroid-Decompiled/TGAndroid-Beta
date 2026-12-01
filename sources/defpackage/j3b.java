package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class j3b implements wpa {
    public final byte a;
    public final a45 b;

    public j3b(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                ub9 ub9Var = (ub9) recyclerView;
                fl0.a(ub9Var, canvas, rectF, ub9Var, a45Var);
                return;
            default:
                ub9 ub9Var2 = (ub9) recyclerView;
                fl0.a(ub9Var2, canvas, rectF, ub9Var2, a45Var);
                return;
        }
    }
}
