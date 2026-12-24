package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class aab implements awa {
    public final byte a;
    public final r75 b;

    public aab(r75 r75Var, byte b) {
        this.a = b;
        this.b = r75Var;
    }

    @Override
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        r75 r75Var = this.b;
        switch (b) {
            case 0:
                bi9 bi9Var = (bi9) recyclerView;
                dm0.a(bi9Var, canvas, rectF, bi9Var, r75Var);
                return;
            default:
                bi9 bi9Var2 = (bi9) recyclerView;
                dm0.a(bi9Var2, canvas, rectF, bi9Var2, r75Var);
                return;
        }
    }
}
