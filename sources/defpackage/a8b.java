package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class a8b implements dua {
    public final byte a;
    public final e75 b;

    public a8b(e75 e75Var, byte b) {
        this.a = b;
        this.b = e75Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        e75 e75Var = this.b;
        switch (b) {
            case 0:
                ag9 ag9Var = (ag9) recyclerView;
                em0.a(ag9Var, canvas, rectF, ag9Var, e75Var);
                return;
            default:
                ag9 ag9Var2 = (ag9) recyclerView;
                em0.a(ag9Var2, canvas, rectF, ag9Var2, e75Var);
                return;
        }
    }
}
