package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class o6b implements lsa {
    public final byte a;
    public final x85 b;

    public o6b(x85 x85Var, byte b) {
        this.a = b;
        this.b = x85Var;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        x85 x85Var = this.b;
        switch (b) {
            case 0:
                kf9 kf9Var = (kf9) recyclerView;
                vm0.a(kf9Var, canvas, rectF, kf9Var, x85Var);
                return;
            default:
                kf9 kf9Var2 = (kf9) recyclerView;
                vm0.a(kf9Var2, canvas, rectF, kf9Var2, x85Var);
                return;
        }
    }
}
