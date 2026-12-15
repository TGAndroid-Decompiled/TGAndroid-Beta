package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class h8b implements jua {
    public final byte a;
    public final j75 b;

    public h8b(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                gg9 gg9Var = (gg9) recyclerView;
                em0.a(gg9Var, canvas, rectF, gg9Var, j75Var);
                return;
            default:
                gg9 gg9Var2 = (gg9) recyclerView;
                em0.a(gg9Var2, canvas, rectF, gg9Var2, j75Var);
                return;
        }
    }
}
