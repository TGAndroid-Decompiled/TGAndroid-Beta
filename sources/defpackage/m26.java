package defpackage;

import android.content.DialogInterface;
public final class m26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final cua c;
    public final Object d;

    public m26(cua cuaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = cuaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        cua cuaVar = this.c;
        switch (b) {
            case 0:
                d36 d36Var = (d36) cuaVar;
                if (d36Var.U1 == ((r26) obj)) {
                    d36Var.U1 = null;
                }
                d36Var.s0(false);
                d36Var.G0(i);
                return;
            default:
                j38 j38Var = (j38) cuaVar;
                j38Var.i2 = null;
                if (((boolean[]) obj)[0]) {
                    j38Var.A0(false);
                }
                j38Var.S0(i);
                return;
        }
    }
}
