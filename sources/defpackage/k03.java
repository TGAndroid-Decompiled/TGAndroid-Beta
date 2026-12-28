package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class k03 extends uf9 {
    public final z85 a = new z85(2);
    public final wie b;
    public final m03 c;

    public k03(m03 m03Var, wie wieVar) {
        this.c = m03Var;
        this.b = wieVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        m03 m03Var = this.c;
        int max = Math.max(0, nm.M(80.0f) + ((int) m03Var.a2.getTranslationY()) + ((int) m03Var.R1.f));
        int u0 = aje.u0(aje.b5, this.b);
        z85 z85Var = this.a;
        z85Var.b(u0);
        z85Var.setBounds(0, max, recyclerView.getWidth(), nm.M(8.0f) + max);
        z85Var.draw(canvas);
        m03Var.U0();
        m03Var.V0();
    }
}
