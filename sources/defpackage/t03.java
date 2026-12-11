package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class t03 extends jf9 {
    public final q65 a = new q65(2);
    public final ewb b;
    public final v03 c;

    public t03(v03 v03Var, ewb ewbVar) {
        this.c = v03Var;
        this.b = ewbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        v03 v03Var = this.c;
        int max = Math.max(0, am.M(80.0f) + ((int) v03Var.X1.getTranslationY()) + ((int) v03Var.O1.f));
        int w0 = jwb.w0(jwb.h5, this.b);
        q65 q65Var = this.a;
        q65Var.b(w0);
        q65Var.setBounds(0, max, recyclerView.getWidth(), am.M(8.0f) + max);
        q65Var.draw(canvas);
        v03Var.T0();
        v03Var.U0();
    }
}
