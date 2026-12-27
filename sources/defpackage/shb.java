package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
public final class shb implements j3b {
    public final byte a;
    public final ad5 b;

    public shb(ad5 ad5Var, byte b) {
        this.a = b;
        this.b = ad5Var;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        ad5 ad5Var = this.b;
        switch (b) {
            case 0:
                oo9 oo9Var = (oo9) recyclerView;
                rn0.a(oo9Var, canvas, rectF, oo9Var, ad5Var);
                return;
            default:
                oo9 oo9Var2 = (oo9) recyclerView;
                rn0.a(oo9Var2, canvas, rectF, oo9Var2, ad5Var);
                return;
        }
    }
}
