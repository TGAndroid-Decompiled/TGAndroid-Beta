package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class m03 extends mh9 {
    public final a95 a = new a95(2);
    public final ule b;
    public final o03 c;

    public m03(o03 o03Var, ule uleVar) {
        this.c = o03Var;
        this.b = uleVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        o03 o03Var = this.c;
        int max = Math.max(0, nm.M(80.0f) + ((int) o03Var.a2.getTranslationY()) + ((int) o03Var.R1.f));
        int u0 = yle.u0(yle.b5, this.b);
        a95 a95Var = this.a;
        a95Var.b(u0);
        a95Var.setBounds(0, max, recyclerView.getWidth(), nm.M(8.0f) + max);
        a95Var.draw(canvas);
        o03Var.U0();
        o03Var.V0();
    }
}
