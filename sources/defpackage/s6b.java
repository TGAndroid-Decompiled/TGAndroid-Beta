package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class s6b implements bta {
    public final byte a;
    public final o65 b;

    public s6b(o65 o65Var, byte b) {
        this.a = b;
        this.b = o65Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        o65 o65Var = this.b;
        switch (b) {
            case 0:
                hf9 hf9Var = (hf9) recyclerView;
                dm0.a(hf9Var, canvas, rectF, hf9Var, o65Var);
                return;
            default:
                hf9 hf9Var2 = (hf9) recyclerView;
                dm0.a(hf9Var2, canvas, rectF, hf9Var2, o65Var);
                return;
        }
    }
}
