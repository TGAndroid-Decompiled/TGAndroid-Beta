package defpackage;

import android.app.Activity;
import android.content.Context;
public final class of1 extends sf1 {
    public final byte K = 1;
    public final sd9 L;

    public of1(pf1 pf1Var, Activity activity, hvb hvbVar) {
        super(activity, hvbVar);
        this.L = pf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        sd9 sd9Var = this.L;
        switch (b) {
            case 0:
                return ((pf1) sd9Var).c.r;
            default:
                m7 m7Var = ((hb2) sd9Var).c.i3.b;
                if (m7Var == null) {
                    return null;
                }
                return m7Var.getText().toString();
        }
    }

    public of1(hb2 hb2Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.L = hb2Var;
    }
}
