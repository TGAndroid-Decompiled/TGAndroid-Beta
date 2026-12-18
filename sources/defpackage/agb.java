package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class agb implements d2b {
    public final byte a;
    public final xb5 b;

    public agb(xb5 xb5Var, byte b) {
        this.a = b;
        this.b = xb5Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        xb5 xb5Var = this.b;
        switch (b) {
            case 0:
                bn9 bn9Var = (bn9) recyclerView;
                um0.a(bn9Var, canvas, rectF, bn9Var, xb5Var);
                return;
            default:
                bn9 bn9Var2 = (bn9) recyclerView;
                um0.a(bn9Var2, canvas, rectF, bn9Var2, xb5Var);
                return;
        }
    }
}
