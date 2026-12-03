package defpackage;

import android.content.DialogInterface;
public final class d26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final qsa c;
    public final Object d;

    public d26(qsa qsaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = qsaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        qsa qsaVar = this.c;
        switch (b) {
            case 0:
                u26 u26Var = (u26) qsaVar;
                if (u26Var.U1 == ((i26) obj)) {
                    u26Var.U1 = null;
                }
                u26Var.s0(false);
                u26Var.G0(i);
                return;
            default:
                c28 c28Var = (c28) qsaVar;
                c28Var.i2 = null;
                if (((boolean[]) obj)[0]) {
                    c28Var.A0(false);
                }
                c28Var.S0(i);
                return;
        }
    }
}
