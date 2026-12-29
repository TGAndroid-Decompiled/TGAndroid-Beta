package defpackage;

import android.app.Activity;
import android.content.Context;
public final class gg1 extends jg1 {
    public final byte O = 0;
    public final bh9 P;

    public gg1(vc vcVar, Activity activity, ule uleVar) {
        super(activity, uleVar);
        this.P = vcVar;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.O;
        bh9 bh9Var = this.P;
        switch (b) {
            case 0:
                return ((ng1) ((vc) bh9Var).d).r;
            default:
                l7 l7Var = ((nb2) ((vc) bh9Var).d).l3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public gg1(vc vcVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.P = vcVar;
    }
}
