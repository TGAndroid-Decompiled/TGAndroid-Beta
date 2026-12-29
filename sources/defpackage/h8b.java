package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class h8b implements eua {
    public final byte a;
    public final y85 b;

    public h8b(y85 y85Var, byte b) {
        this.a = b;
        this.b = y85Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        y85 y85Var = this.b;
        switch (b) {
            case 0:
                ch9 ch9Var = (ch9) recyclerView;
                vm0.a(ch9Var, canvas, rectF, ch9Var, y85Var);
                return;
            default:
                ch9 ch9Var2 = (ch9) recyclerView;
                vm0.a(ch9Var2, canvas, rectF, ch9Var2, y85Var);
                return;
        }
    }
}
