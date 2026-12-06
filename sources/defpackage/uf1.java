package defpackage;

import android.app.Activity;
import android.content.Context;
public final class uf1 extends yf1 {
    public final byte K = 1;
    public final be9 L;

    public uf1(vf1 vf1Var, Activity activity, nvb nvbVar) {
        super(activity, nvbVar);
        this.L = vf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        be9 be9Var = this.L;
        switch (b) {
            case 0:
                return ((vf1) be9Var).c.r;
            default:
                n7 n7Var = ((mb2) be9Var).c.j3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public uf1(mb2 mb2Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.L = mb2Var;
    }
}
