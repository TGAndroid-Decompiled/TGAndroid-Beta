package defpackage;

import android.content.DialogInterface;
public final class ml1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final cv1 b;

    public ml1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                jr1 jr1Var = cv1Var.m2;
                if (jr1Var != null) {
                    jr1Var.c(false);
                    return;
                }
                return;
            case 1:
                cv1Var.D9();
                return;
            case 2:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 3:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 4:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 5:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 6:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 7:
                cv1Var.wc = null;
                return;
            default:
                cv1Var.x6(false, true, 0.0f);
                return;
        }
    }
}
