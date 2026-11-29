package defpackage;

import android.app.Activity;
import android.content.Context;
public final class nf1 extends rf1 {
    public final byte K = 0;
    public final t99 L;

    public nf1(of1 of1Var, Activity activity, wqb wqbVar) {
        super(activity, wqbVar);
        this.L = of1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        t99 t99Var = this.L;
        switch (b) {
            case 0:
                return ((of1) t99Var).c.r;
            default:
                l7 l7Var = ((wa2) t99Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public nf1(wa2 wa2Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.L = wa2Var;
    }
}
