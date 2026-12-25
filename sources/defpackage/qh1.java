package defpackage;

import android.app.Activity;
import android.content.Context;
public final class qh1 extends uh1 {
    public final byte O = 0;
    public final tn9 P;

    public qh1(rh1 rh1Var, Activity activity, z6c z6cVar) {
        super(activity, z6cVar);
        this.P = rh1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.O;
        tn9 tn9Var = this.P;
        switch (b) {
            case 0:
                return ((rh1) tn9Var).c.r;
            default:
                n7 n7Var = ((vd2) tn9Var).c.l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public qh1(vd2 vd2Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.P = vd2Var;
    }
}
