package defpackage;

import android.content.DialogInterface;
public final class v46 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final qwa c;
    public final Object d;

    public v46(qwa qwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = qwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        qwa qwaVar = this.c;
        switch (b) {
            case 0:
                m56 m56Var = (m56) qwaVar;
                if (m56Var.B1 == ((a56) obj)) {
                    m56Var.B1 = null;
                }
                m56Var.k0(false);
                m56Var.y0(i);
                return;
            default:
                u58 u58Var = (u58) qwaVar;
                u58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    u58Var.s0(false);
                }
                u58Var.L0(i);
                return;
        }
    }
}
