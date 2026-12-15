package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class g13 extends lg9 {
    public final g75 a = new g75(2);
    public final rxb b;
    public final i13 c;

    public g13(i13 i13Var, rxb rxbVar) {
        this.c = i13Var;
        this.b = rxbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        i13 i13Var = this.c;
        int max = Math.max(0, bm.M(80.0f) + ((int) i13Var.X1.getTranslationY()) + ((int) i13Var.O1.f));
        int u0 = vxb.u0(vxb.b5, this.b);
        g75 g75Var = this.a;
        g75Var.b(u0);
        g75Var.setBounds(0, max, recyclerView.getWidth(), bm.M(8.0f) + max);
        g75Var.draw(canvas);
        i13Var.T0();
        i13Var.U0();
    }
}
