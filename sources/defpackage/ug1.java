package defpackage;

import android.app.Activity;
import android.content.Context;
public final class ug1 extends yg1 {
    public final byte N = 1;
    public final an9 O;

    public ug1(vg1 vg1Var, Activity activity, f6c f6cVar) {
        super(activity, f6cVar);
        this.O = vg1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.N;
        an9 an9Var = this.O;
        switch (b) {
            case 0:
                return ((vg1) an9Var).c.r;
            default:
                n7 n7Var = ((vc2) an9Var).c.m3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public ug1(vc2 vc2Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.O = vc2Var;
    }
}
