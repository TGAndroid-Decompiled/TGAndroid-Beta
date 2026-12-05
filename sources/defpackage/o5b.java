package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class o5b implements sra {
    public final byte a;
    public final e55 b;

    public o5b(e55 e55Var, byte b) {
        this.a = b;
        this.b = e55Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        e55 e55Var = this.b;
        switch (b) {
            case 0:
                td9 td9Var = (td9) recyclerView;
                sl0.a(td9Var, canvas, rectF, td9Var, e55Var);
                return;
            default:
                td9 td9Var2 = (td9) recyclerView;
                sl0.a(td9Var2, canvas, rectF, td9Var2, e55Var);
                return;
        }
    }
}
