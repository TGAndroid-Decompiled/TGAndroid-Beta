package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class g13 extends rg9 {
    public final l75 a = new l75(2);
    public final cyb b;
    public final i13 c;

    public g13(i13 i13Var, cyb cybVar) {
        this.c = i13Var;
        this.b = cybVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        i13 i13Var = this.c;
        int max = Math.max(0, bm.M(80.0f) + ((int) i13Var.X1.getTranslationY()) + ((int) i13Var.O1.f));
        int u0 = gyb.u0(gyb.b5, this.b);
        l75 l75Var = this.a;
        l75Var.b(u0);
        l75Var.setBounds(0, max, recyclerView.getWidth(), bm.M(8.0f) + max);
        l75Var.draw(canvas);
        i13Var.T0();
        i13Var.U0();
    }
}
