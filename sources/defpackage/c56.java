package defpackage;

import android.content.DialogInterface;
public final class c56 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final ava c;
    public final Object d;

    public c56(ava avaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = avaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        ava avaVar = this.c;
        switch (b) {
            case 0:
                t56 t56Var = (t56) avaVar;
                if (t56Var.F1 == ((i56) obj)) {
                    t56Var.F1 = null;
                }
                t56Var.k0(false);
                t56Var.y0(i);
                return;
            default:
                y58 y58Var = (y58) avaVar;
                y58Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    y58Var.s0(false);
                }
                y58Var.L0(i);
                return;
        }
    }
}
