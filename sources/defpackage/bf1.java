package defpackage;

import android.app.Activity;
import android.content.Context;
public final class bf1 extends ff1 {
    public final byte K = 0;
    public final tb9 L;

    public bf1(cf1 cf1Var, Activity activity, atb atbVar) {
        super(activity, atbVar);
        this.L = cf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        tb9 tb9Var = this.L;
        switch (b) {
            case 0:
                return ((cf1) tb9Var).c.r;
            default:
                l7 l7Var = ((ua2) tb9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public bf1(ua2 ua2Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.L = ua2Var;
    }
}
