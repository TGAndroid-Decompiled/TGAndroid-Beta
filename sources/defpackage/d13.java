package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class d13 extends mi9 {
    public final t75 a = new t75(2);
    public final k0c b;
    public final f13 c;

    public d13(f13 f13Var, k0c k0cVar) {
        this.c = f13Var;
        this.b = k0cVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        f13 f13Var = this.c;
        int max = Math.max(0, bm.M(80.0f) + ((int) f13Var.X1.getTranslationY()) + ((int) f13Var.O1.f));
        int u0 = p0c.u0(p0c.b5, this.b);
        t75 t75Var = this.a;
        t75Var.b(u0);
        t75Var.setBounds(0, max, recyclerView.getWidth(), bm.M(8.0f) + max);
        t75Var.draw(canvas);
        f13Var.U0();
        f13Var.V0();
    }
}
