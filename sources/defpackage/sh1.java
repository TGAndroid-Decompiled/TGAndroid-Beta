package defpackage;

import android.app.Activity;
import android.content.Context;
public final class sh1 extends wh1 {
    public final byte O = 0;
    public final to9 P;

    public sh1(th1 th1Var, Activity activity, h8c h8cVar) {
        super(activity, h8cVar);
        this.P = th1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.O;
        to9 to9Var = this.P;
        switch (b) {
            case 0:
                return ((th1) to9Var).c.r;
            default:
                n7 n7Var = ((wd2) to9Var).c.l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public sh1(wd2 wd2Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.P = wd2Var;
    }
}
