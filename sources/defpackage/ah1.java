package defpackage;

import android.content.Context;
public final class ah1 extends mi5 {
    public final t96 r;

    public ah1(Context context, ysb ysbVar) {
        super(context, ysbVar);
        int i;
        t96 t96Var = new t96(context, ysbVar);
        this.r = t96Var;
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, ctb.z6, ysbVar);
        aub.G(t96Var, ctb.L6, ysbVar);
        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        if (ve6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(t96Var, uxe.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
