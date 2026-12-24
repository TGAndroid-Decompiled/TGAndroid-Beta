package defpackage;

import android.content.DialogInterface;
public final class g56 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final pya c;
    public final Object d;

    public g56(pya pyaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = pyaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        pya pyaVar = this.c;
        switch (b) {
            case 0:
                y56 y56Var = (y56) pyaVar;
                if (y56Var.C1 == ((m56) obj)) {
                    y56Var.C1 = null;
                }
                y56Var.l0(false);
                y56Var.z0(i);
                return;
            default:
                l78 l78Var = (l78) pyaVar;
                l78Var.R1 = null;
                if (((boolean[]) obj)[0]) {
                    l78Var.s0(false);
                }
                l78Var.L0(i);
                return;
        }
    }
}
