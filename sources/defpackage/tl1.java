package defpackage;

import android.content.DialogInterface;
public final class tl1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final cv1 b;

    public tl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.oc(false);
                return;
            default:
                cv1Var.oc(false);
                return;
        }
    }
}
