package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class n33 extends fp9 {
    public final id5 a = new id5(2);
    public final h8c b;
    public final p33 c;

    public n33(p33 p33Var, h8c h8cVar) {
        this.c = p33Var;
        this.b = h8cVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        p33 p33Var = this.c;
        int max = Math.max(0, cn.M(80.0f) + ((int) p33Var.a2.getTranslationY()) + ((int) p33Var.R1.f));
        int u0 = l8c.u0(l8c.b5, this.b);
        id5 id5Var = this.a;
        id5Var.b(u0);
        id5Var.setBounds(0, max, recyclerView.getWidth(), cn.M(8.0f) + max);
        id5Var.draw(canvas);
        p33Var.U0();
        p33Var.V0();
    }
}
