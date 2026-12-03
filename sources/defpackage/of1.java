package defpackage;

import android.app.Activity;
import android.content.Context;
public final class of1 extends sf1 {
    public final byte K = 1;
    public final kc9 L;

    public of1(pf1 pf1Var, Activity activity, rtb rtbVar) {
        super(activity, rtbVar);
        this.L = pf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        kc9 kc9Var = this.L;
        switch (b) {
            case 0:
                return ((pf1) kc9Var).c.r;
            default:
                l7 l7Var = ((hb2) kc9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public of1(hb2 hb2Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.L = hb2Var;
    }
}
