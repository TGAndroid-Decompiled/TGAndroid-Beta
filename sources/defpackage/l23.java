package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class l23 extends mn9 {
    public final zb5 a = new zb5(2);
    public final f6c b;
    public final n23 c;

    public l23(n23 n23Var, f6c f6cVar) {
        this.c = n23Var;
        this.b = f6cVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        n23 n23Var = this.c;
        int max = Math.max(0, cm.M(80.0f) + ((int) n23Var.a2.getTranslationY()) + ((int) n23Var.R1.f));
        int u0 = j6c.u0(j6c.b5, this.b);
        zb5 zb5Var = this.a;
        zb5Var.b(u0);
        zb5Var.setBounds(0, max, recyclerView.getWidth(), cm.M(8.0f) + max);
        zb5Var.draw(canvas);
        n23Var.T0();
        n23Var.U0();
    }
}
