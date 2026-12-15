package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class e8b implements hua {
    public final byte a;
    public final h75 b;

    public e8b(h75 h75Var, byte b) {
        this.a = b;
        this.b = h75Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        h75 h75Var = this.b;
        switch (b) {
            case 0:
                eg9 eg9Var = (eg9) recyclerView;
                em0.a(eg9Var, canvas, rectF, eg9Var, h75Var);
                return;
            default:
                eg9 eg9Var2 = (eg9) recyclerView;
                em0.a(eg9Var2, canvas, rectF, eg9Var2, h75Var);
                return;
        }
    }
}
