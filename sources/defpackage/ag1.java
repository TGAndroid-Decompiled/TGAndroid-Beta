package defpackage;

import android.app.Activity;
import android.content.Context;
public final class ag1 extends eg1 {
    public final byte K = 0;
    public final zf9 L;

    public ag1(bg1 bg1Var, Activity activity, rxb rxbVar) {
        super(activity, rxbVar);
        this.L = bg1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        zf9 zf9Var = this.L;
        switch (b) {
            case 0:
                return ((bg1) zf9Var).c.r;
            default:
                n7 n7Var = ((sb2) zf9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public ag1(sb2 sb2Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.L = sb2Var;
    }
}
