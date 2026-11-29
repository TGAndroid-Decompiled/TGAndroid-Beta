package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class e1b implements qna {
    public final byte a;
    public final d35 b;

    public e1b(d35 d35Var, byte b) {
        this.a = b;
        this.b = d35Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        d35 d35Var = this.b;
        switch (b) {
            case 0:
                u99 u99Var = (u99) recyclerView;
                ul0.a(u99Var, canvas, rectF, u99Var, d35Var);
                return;
            default:
                u99 u99Var2 = (u99) recyclerView;
                ul0.a(u99Var2, canvas, rectF, u99Var2, d35Var);
                return;
        }
    }
}
