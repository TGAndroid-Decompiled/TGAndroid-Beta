package defpackage;

import android.content.Context;
public final class vh1 extends yk5 {
    public final hc6 r;

    public vh1(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i;
        hc6 hc6Var = new hc6(context, ewbVar);
        this.r = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        hxb.G(hc6Var, jwb.L6, ewbVar);
        hc6Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(hc6Var, b1f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
