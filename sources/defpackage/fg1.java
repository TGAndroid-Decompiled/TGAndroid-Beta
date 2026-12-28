package defpackage;

import android.app.Activity;
import android.content.Context;
public final class fg1 extends ig1 {
    public final byte O = 0;
    public final jf9 P;

    public fg1(vc vcVar, Activity activity, wie wieVar) {
        super(activity, wieVar);
        this.P = vcVar;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.O;
        jf9 jf9Var = this.P;
        switch (b) {
            case 0:
                return ((mg1) ((vc) jf9Var).d).r;
            default:
                l7 l7Var = ((mb2) ((vc) jf9Var).d).l3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public fg1(vc vcVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.P = vcVar;
    }
}
