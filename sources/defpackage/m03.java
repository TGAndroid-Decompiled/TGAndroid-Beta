package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class m03 extends zc9 {
    public final x45 a = new x45(2);
    public final stb b;
    public final o03 c;

    public m03(o03 o03Var, stb stbVar) {
        this.c = o03Var;
        this.b = stbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        o03 o03Var = this.c;
        int max = Math.max(0, ol.M(80.0f) + ((int) o03Var.X1.getTranslationY()) + ((int) o03Var.O1.f));
        int v0 = xtb.v0(xtb.h5, this.b);
        x45 x45Var = this.a;
        x45Var.b(v0);
        x45Var.setBounds(0, max, recyclerView.getWidth(), ol.M(8.0f) + max);
        x45Var.draw(canvas);
        o03Var.T0();
        o03Var.U0();
    }
}
