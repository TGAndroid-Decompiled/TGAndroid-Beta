package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class r03 extends oe9 {
    public final m55 a = new m55(2);
    public final nvb b;
    public final t03 c;

    public r03(t03 t03Var, nvb nvbVar) {
        this.c = t03Var;
        this.b = nvbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        t03 t03Var = this.c;
        int max = Math.max(0, ul.M(80.0f) + ((int) t03Var.X1.getTranslationY()) + ((int) t03Var.O1.f));
        int w0 = svb.w0(svb.h5, this.b);
        m55 m55Var = this.a;
        m55Var.b(w0);
        m55Var.setBounds(0, max, recyclerView.getWidth(), ul.M(8.0f) + max);
        m55Var.draw(canvas);
        t03Var.T0();
        t03Var.U0();
    }
}
