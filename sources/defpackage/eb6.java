package defpackage;

import android.content.DialogInterface;
public final class eb6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final k5b c;
    public final Object d;

    public eb6(k5b k5bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = k5bVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        k5b k5bVar = this.c;
        switch (b) {
            case 0:
                wb6 wb6Var = (wb6) k5bVar;
                if (wb6Var.F1 == ((kb6) obj)) {
                    wb6Var.F1 = null;
                }
                wb6Var.l0(false);
                wb6Var.z0(i);
                return;
            default:
                xc8 xc8Var = (xc8) k5bVar;
                xc8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    xc8Var.s0(false);
                }
                xc8Var.L0(i);
                return;
        }
    }
}
