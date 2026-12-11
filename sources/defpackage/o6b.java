package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class o6b implements usa {
    public final byte a;
    public final o65 b;

    public o6b(o65 o65Var, byte b) {
        this.a = b;
        this.b = o65Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        o65 o65Var = this.b;
        switch (b) {
            case 0:
                ye9 ye9Var = (ye9) recyclerView;
                em0.a(ye9Var, canvas, rectF, ye9Var, o65Var);
                return;
            default:
                ye9 ye9Var2 = (ye9) recyclerView;
                em0.a(ye9Var2, canvas, rectF, ye9Var2, o65Var);
                return;
        }
    }
}
