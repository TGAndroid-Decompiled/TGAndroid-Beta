package defpackage;

import android.content.DialogInterface;
public final class s46 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final nwa c;
    public final Object d;

    public s46(nwa nwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = nwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        nwa nwaVar = this.c;
        switch (b) {
            case 0:
                j56 j56Var = (j56) nwaVar;
                if (j56Var.B1 == ((x46) obj)) {
                    j56Var.B1 = null;
                }
                j56Var.k0(false);
                j56Var.y0(i);
                return;
            default:
                r58 r58Var = (r58) nwaVar;
                r58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    r58Var.s0(false);
                }
                r58Var.L0(i);
                return;
        }
    }
}
