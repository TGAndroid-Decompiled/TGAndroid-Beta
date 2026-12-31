package defpackage;

import android.app.Activity;
import android.content.Context;
public final class rf1 extends uf1 {
    public final byte O = 0;
    public final qb9 P;

    public rf1(xc xcVar, Activity activity, wue wueVar) {
        super(activity, wueVar);
        this.P = xcVar;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.O;
        qb9 qb9Var = this.P;
        switch (b) {
            case 0:
                return ((yf1) ((xc) qb9Var).d).r;
            default:
                n7 n7Var = ((fa2) ((xc) qb9Var).d).l3.b;
                if (n7Var == null) {
                    return null;
                }
                return n7Var.getText().toString();
        }
    }

    public rf1(xc xcVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.P = xcVar;
    }
}
