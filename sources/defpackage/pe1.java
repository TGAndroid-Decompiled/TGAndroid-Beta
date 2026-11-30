package defpackage;

import android.app.Activity;
import android.content.Context;
public final class pe1 extends te1 {
    public final byte K = 1;
    public final qa9 L;

    public pe1(qe1 qe1Var, Activity activity, trb trbVar) {
        super(activity, trbVar);
        this.L = qe1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        qa9 qa9Var = this.L;
        switch (b) {
            case 0:
                return ((qe1) qa9Var).c.r;
            default:
                l7 l7Var = ((aa2) qa9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public pe1(aa2 aa2Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.L = aa2Var;
    }
}
