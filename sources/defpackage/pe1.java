package defpackage;

import android.app.Activity;
import android.content.Context;
public final class pe1 extends te1 {
    public final byte K = 0;
    public final k99 L;

    public pe1(qe1 qe1Var, Activity activity, kqb kqbVar) {
        super(activity, kqbVar);
        this.L = qe1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        k99 k99Var = this.L;
        switch (b) {
            case 0:
                return ((qe1) k99Var).c.r;
            default:
                l7 l7Var = ((z92) k99Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public pe1(z92 z92Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.L = z92Var;
    }
}
