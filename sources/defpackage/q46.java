package defpackage;

import android.content.DialogInterface;
public final class q46 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final kwa c;
    public final Object d;

    public q46(kwa kwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = kwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        kwa kwaVar = this.c;
        switch (b) {
            case 0:
                h56 h56Var = (h56) kwaVar;
                if (h56Var.B1 == ((v46) obj)) {
                    h56Var.B1 = null;
                }
                h56Var.k0(false);
                h56Var.y0(i);
                return;
            default:
                o58 o58Var = (o58) kwaVar;
                o58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    o58Var.s0(false);
                }
                o58Var.L0(i);
                return;
        }
    }
}
