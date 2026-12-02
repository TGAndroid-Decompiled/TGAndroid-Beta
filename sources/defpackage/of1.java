package defpackage;

import android.app.Activity;
import android.content.Context;
public final class of1 extends sf1 {
    public final byte K = 1;
    public final lc9 L;

    public of1(pf1 pf1Var, Activity activity, stb stbVar) {
        super(activity, stbVar);
        this.L = pf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        lc9 lc9Var = this.L;
        switch (b) {
            case 0:
                return ((pf1) lc9Var).c.r;
            default:
                l7 l7Var = ((hb2) lc9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public of1(hb2 hb2Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.L = hb2Var;
    }
}
