package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class tz2 extends hc9 {
    public final d45 a = new d45(2);
    public final ysb b;
    public final vz2 c;

    public tz2(vz2 vz2Var, ysb ysbVar) {
        this.c = vz2Var;
        this.b = ysbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        vz2 vz2Var = this.c;
        int max = Math.max(0, gl.M(80.0f) + ((int) vz2Var.X1.getTranslationY()) + ((int) vz2Var.O1.f));
        int v0 = ctb.v0(ctb.h5, this.b);
        d45 d45Var = this.a;
        d45Var.b(v0);
        d45Var.setBounds(0, max, recyclerView.getWidth(), gl.M(8.0f) + max);
        d45Var.draw(canvas);
        vz2Var.T0();
        vz2Var.U0();
    }
}
