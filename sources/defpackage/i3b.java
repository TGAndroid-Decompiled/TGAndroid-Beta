package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class i3b implements vpa {
    public final byte a;
    public final b45 b;

    public i3b(b45 b45Var, byte b) {
        this.a = b;
        this.b = b45Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        b45 b45Var = this.b;
        switch (b) {
            case 0:
                tb9 tb9Var = (tb9) recyclerView;
                fl0.a(tb9Var, canvas, rectF, tb9Var, b45Var);
                return;
            default:
                tb9 tb9Var2 = (tb9) recyclerView;
                fl0.a(tb9Var2, canvas, rectF, tb9Var2, b45Var);
                return;
        }
    }
}
