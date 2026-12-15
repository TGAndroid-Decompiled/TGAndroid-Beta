package defpackage;

import android.content.DialogInterface;
public final class t46 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final owa c;
    public final Object d;

    public t46(owa owaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = owaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        owa owaVar = this.c;
        switch (b) {
            case 0:
                k56 k56Var = (k56) owaVar;
                if (k56Var.B1 == ((y46) obj)) {
                    k56Var.B1 = null;
                }
                k56Var.k0(false);
                k56Var.y0(i);
                return;
            default:
                s58 s58Var = (s58) owaVar;
                s58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    s58Var.s0(false);
                }
                s58Var.L0(i);
                return;
        }
    }
}
