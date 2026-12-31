package defpackage;

import android.content.DialogInterface;
public final class s16 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final dqa c;
    public final Object d;

    public s16(dqa dqaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = dqaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        dqa dqaVar = this.c;
        switch (b) {
            case 0:
                j26 j26Var = (j26) dqaVar;
                if (j26Var.F1 == ((y16) obj)) {
                    j26Var.F1 = null;
                }
                j26Var.k0(false);
                j26Var.y0(i);
                return;
            default:
                g38 g38Var = (g38) dqaVar;
                g38Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    g38Var.s0(false);
                }
                g38Var.L0(i);
                return;
        }
    }
}
