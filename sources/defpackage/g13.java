package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class g13 extends og9 {
    public final i75 a = new i75(2);
    public final yxb b;
    public final i13 c;

    public g13(i13 i13Var, yxb yxbVar) {
        this.c = i13Var;
        this.b = yxbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        i13 i13Var = this.c;
        int max = Math.max(0, bm.M(80.0f) + ((int) i13Var.X1.getTranslationY()) + ((int) i13Var.O1.f));
        int u0 = cyb.u0(cyb.b5, this.b);
        i75 i75Var = this.a;
        i75Var.b(u0);
        i75Var.setBounds(0, max, recyclerView.getWidth(), bm.M(8.0f) + max);
        i75Var.draw(canvas);
        i13Var.T0();
        i13Var.U0();
    }
}
