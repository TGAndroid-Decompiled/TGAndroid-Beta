package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class tz2 extends ec9 {
    public final c45 a = new c45(2);
    public final vsb b;
    public final vz2 c;

    public tz2(vz2 vz2Var, vsb vsbVar) {
        this.c = vz2Var;
        this.b = vsbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        vz2 vz2Var = this.c;
        int max = Math.max(0, gl.M(80.0f) + ((int) vz2Var.X1.getTranslationY()) + ((int) vz2Var.O1.f));
        int v0 = zsb.v0(zsb.h5, this.b);
        c45 c45Var = this.a;
        c45Var.b(v0);
        c45Var.setBounds(0, max, recyclerView.getWidth(), gl.M(8.0f) + max);
        c45Var.draw(canvas);
        vz2Var.T0();
        vz2Var.U0();
    }
}
