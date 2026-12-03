package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class n03 extends zc9 {
    public final y45 a = new y45(2);
    public final stb b;
    public final p03 c;

    public n03(p03 p03Var, stb stbVar) {
        this.c = p03Var;
        this.b = stbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        p03 p03Var = this.c;
        int max = Math.max(0, pl.M(80.0f) + ((int) p03Var.X1.getTranslationY()) + ((int) p03Var.O1.f));
        int v0 = wtb.v0(wtb.h5, this.b);
        y45 y45Var = this.a;
        y45Var.b(v0);
        y45Var.setBounds(0, max, recyclerView.getWidth(), pl.M(8.0f) + max);
        y45Var.draw(canvas);
        p03Var.T0();
        p03Var.U0();
    }
}
