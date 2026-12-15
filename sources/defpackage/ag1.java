package defpackage;

import android.app.Activity;
import android.content.Context;
public final class ag1 extends eg1 {
    public final byte K = 0;
    public final dg9 L;

    public ag1(bg1 bg1Var, Activity activity, ayb aybVar) {
        super(activity, aybVar);
        this.L = bg1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        dg9 dg9Var = this.L;
        switch (b) {
            case 0:
                return ((bg1) dg9Var).c.r;
            default:
                n7 n7Var = ((sb2) dg9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public ag1(sb2 sb2Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.L = sb2Var;
    }
}
