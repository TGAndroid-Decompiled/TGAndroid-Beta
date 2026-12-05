package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class m03 extends ee9 {
    public final g55 a = new g55(2);
    public final hvb b;
    public final o03 c;

    public m03(o03 o03Var, hvb hvbVar) {
        this.c = o03Var;
        this.b = hvbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        o03 o03Var = this.c;
        int max = Math.max(0, pl.M(80.0f) + ((int) o03Var.X1.getTranslationY()) + ((int) o03Var.O1.f));
        int v0 = lvb.v0(lvb.h5, this.b);
        g55 g55Var = this.a;
        g55Var.b(v0);
        g55Var.setBounds(0, max, recyclerView.getWidth(), pl.M(8.0f) + max);
        g55Var.draw(canvas);
        o03Var.T0();
        o03Var.U0();
    }
}
