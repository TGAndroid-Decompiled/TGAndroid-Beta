package defpackage;

import android.content.DialogInterface;
public final class b26 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final psa c;
    public final Object d;

    public b26(psa psaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = psaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        psa psaVar = this.c;
        switch (b) {
            case 0:
                s26 s26Var = (s26) psaVar;
                if (s26Var.U1 == ((g26) obj)) {
                    s26Var.U1 = null;
                }
                s26Var.s0(false);
                s26Var.G0(i);
                return;
            default:
                b28 b28Var = (b28) psaVar;
                b28Var.i2 = null;
                if (((boolean[]) obj)[0]) {
                    b28Var.A0(false);
                }
                b28Var.S0(i);
                return;
        }
    }
}
