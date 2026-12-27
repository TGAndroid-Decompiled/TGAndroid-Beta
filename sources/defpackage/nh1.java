package defpackage;

import android.app.Activity;
import android.content.Context;
public final class nh1 extends qh1 {
    public final byte O = 0;
    public final no9 P;

    public nh1(zc zcVar, Activity activity, krd krdVar) {
        super(activity, krdVar);
        this.P = zcVar;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.O;
        no9 no9Var = this.P;
        switch (b) {
            case 0:
                return ((uh1) ((zc) no9Var).d).r;
            default:
                n7 n7Var = ((pd2) ((zc) no9Var).d).l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public nh1(zc zcVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.P = zcVar;
    }
}
