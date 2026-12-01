package defpackage;

import android.content.Context;
public final class ah1 extends li5 {
    public final t96 r;

    public ah1(Context context, atb atbVar) {
        super(context, atbVar);
        int i;
        t96 t96Var = new t96(context, atbVar);
        this.r = t96Var;
        t96Var.setTextSize(1, 14.0f);
        cub.X(t96Var, etb.z6, atbVar);
        cub.G(t96Var, etb.L6, atbVar);
        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(t96Var, vxe.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
