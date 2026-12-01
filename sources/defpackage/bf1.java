package defpackage;

import android.app.Activity;
import android.content.Context;
public final class bf1 extends ff1 {
    public final byte K = 0;
    public final pb9 L;

    public bf1(cf1 cf1Var, Activity activity, vsb vsbVar) {
        super(activity, vsbVar);
        this.L = cf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        pb9 pb9Var = this.L;
        switch (b) {
            case 0:
                return ((cf1) pb9Var).c.r;
            default:
                l7 l7Var = ((ua2) pb9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public bf1(ua2 ua2Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.L = ua2Var;
    }
}
